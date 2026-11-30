package com.campuscore.attendance.dto;

public record DefaulterAlertRequest(
        String enrollmentNo,
        String studentName,
        String email,
        String subjectName,
        double percentage,
        long attendedLectures,
        long totalLectures
) {}
