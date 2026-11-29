package com.campuscore.attendance.dto;

public interface FixStudentAttendanceProjection {

        String getEnrollmentNo();
        String getStudentName();
        Long getTotalLectures();
        Long getAttendedLectures();
        Long getAbsentLectures();
        Long getLeaveLectures();
    }

