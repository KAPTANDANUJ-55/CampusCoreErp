package com.campuscore.submissions_service.repository;

import com.campuscore.submissions_service.entity.SubmissionTask;
import com.campuscore.submissions_service.entity.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubmissionTaskRepository extends JpaRepository<SubmissionTask, Long> {

    List<SubmissionTask> findBySemesterOrderByDueDateAsc(Integer semester);

    List<SubmissionTask> findByCreatedByTeacherIdOrderByCreatedAtDesc(String teacherId);

    List<SubmissionTask> findBySemesterAndStatusOrderByDueDateAsc(Integer semester, TaskStatus status);
}