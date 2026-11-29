package com.campuscore.attendance.repository;

import com.campuscore.attendance.dto.FixStudentAttendanceProjection;
import com.campuscore.attendance.dto.StudentSummaryDto;
import com.campuscore.attendance.entity.StudentAttendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepo extends JpaRepository<StudentAttendance, Integer> {
    @Query("""
        SELECT a.studentEnrollment AS enrollmentNo,
               MAX(a.studentName) AS studentName,
               COUNT(a) AS totalLectures,
               COALESCE(SUM(CASE WHEN a.status IN (
                   com.campuscore.attendance.enums.AttendanceStatus.PRESENT,
                   com.campuscore.attendance.enums.AttendanceStatus.LATE
               ) THEN 1L ELSE 0L END), 0L) AS attendedLectures,
               COALESCE(SUM(CASE WHEN a.status = com.campuscore.attendance.enums.AttendanceStatus.ABSENT THEN 1L ELSE 0L END), 0L) AS absentLectures,
               COALESCE(SUM(CASE WHEN a.status = com.campuscore.attendance.enums.AttendanceStatus.ON_LEAVE THEN 1L ELSE 0L END), 0L) AS leaveLectures
        FROM StudentAttendance a
        GROUP BY a.studentEnrollment
    """)
    List<FixStudentAttendanceProjection> getAllStudentSummaries();

    @Query("""
        SELECT a.studentEnrollment AS enrollmentNo,
               MAX(a.studentName) AS studentName,
               COUNT(a) AS totalLectures,
               COALESCE(SUM(CASE WHEN a.status IN (
                   com.campuscore.attendance.enums.AttendanceStatus.PRESENT,
                   com.campuscore.attendance.enums.AttendanceStatus.LATE
               ) THEN 1L ELSE 0L END), 0L) AS attendedLectures,
               COALESCE(SUM(CASE WHEN a.status = com.campuscore.attendance.enums.AttendanceStatus.ABSENT THEN 1L ELSE 0L END), 0L) AS absentLectures,
               COALESCE(SUM(CASE WHEN a.status = com.campuscore.attendance.enums.AttendanceStatus.ON_LEAVE THEN 1L ELSE 0L END), 0L) AS leaveLectures
        FROM StudentAttendance a
        WHERE a.studentEnrollment = :enrollment
        GROUP BY a.studentEnrollment
    """)
    Optional<FixStudentAttendanceProjection> getStudentSummaryByEnrollment(@Param("enrollment") String enrollment);
        List<StudentAttendance> findByStudentEnrollment(String enrollmentNo);
}
