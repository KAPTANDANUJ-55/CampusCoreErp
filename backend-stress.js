import http from 'k6/http';
import { check, sleep } from 'k6';
import { Counter, Trend } from 'k6/metrics';

const instanceHits = new Counter('instance_hits');
const writeLatency = new Trend('backend_write_ms', true);
const readLatency = new Trend('backend_read_ms', true);

const JWT_TOKEN = __ENV.JWT_TOKEN || '';
const BASE_URL = 'http://localhost:9076';

export const options = {
  // Windows pe local socket exhaustion rokne ke liye TCP connections reuse honge
  noConnectionReuse: false,
  stages: [
    { duration: '10s', target: 25 },  // Warm-up (HikariCP pool & JVM JIT warm-up)
    { duration: '20s', target: 75 },  // Medium college traffic
    { duration: '20s', target: 150 }, // High spike (150 concurrent active users = ~1,500+ real students)
    { duration: '10s', target: 0 },   // Cool-down
  ],
  thresholds: {
    http_req_failed: ['rate<0.01'],       // < 1% errors
    http_req_duration: ['p(95)<250'],     // 95% requests under 250ms
    backend_write_ms: ['p(95)<300'],      // DB batch writes under 300ms
    backend_read_ms: ['p(95)<200'],       // DB reads under 200ms
  },
};

const headers = {
  'Content-Type': 'application/json',
  Authorization: `Bearer ${JWT_TOKEN}`,
};

export default function () {
  // 1. Load Balancer & Eureka Routing Check
  const infoRes = http.get(`${BASE_URL}/api/v1/attendance/info`, { headers });
  readLatency.add(infoRes.timings.duration);
  if (infoRes.status === 200 && infoRes.body) {
    instanceHits.add(1, { instance: infoRes.body.trim() });
  }
  check(infoRes, { '1. Gateway->Attendance (/info) 200': (r) => r.status === 200 });

  // 2. Real MySQL Batch Write (Faculty submitting attendance)
  const payload = JSON.stringify([
    {
      subjectCode: 'LOADTEST101',
      lectureDate: '2026-11-29',
      facultyId: '3243343233',
      studentEnrollment: `25160107${__VU}`,
      studentName: `LoadTest_Student_${__VU}`,
      status: __ITER % 4 === 0 ? 'ABSENT' : 'PRESENT',
    },
  ]);
  const writeRes = http.post(`${BASE_URL}/api/v1/attendance/student/batch`, payload, { headers });
  writeLatency.add(writeRes.timings.duration);
  check(writeRes, { '2. MySQL Batch Write (POST) 200': (r) => r.status === 200 });

  // 3. Real MySQL Read (Student checking stats)
  const readRes = http.get(`${BASE_URL}/api/v1/attendance/student/25160107${__VU}`, { headers });
  readLatency.add(readRes.timings.duration);
  check(readRes, { '3. MySQL Stats Read (GET) 200': (r) => r.status === 200 });

  sleep(0.5); // Realistic pacing (6 requests/sec per user = ~900 req/sec at peak)
}