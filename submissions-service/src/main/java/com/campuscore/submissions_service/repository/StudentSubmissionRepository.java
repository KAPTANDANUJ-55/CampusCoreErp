package com.campuscore.submissions_service.repository;

import com.campuscore.submissions_service. entity.StudentSubmission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentSubmissionRepository extends JpaRepository<StudentSubmission, Long> {

    List<StudentSubmission> findByTaskIdOrderBySubmittedAtDesc(Long taskId);

    Optional<StudentSubmission> findByTaskIdAndStudentId(Long taskId, String studentId);

    List<StudentSubmission> findByStudentId(String studentId);

    long countByTaskId(Long taskId);
}