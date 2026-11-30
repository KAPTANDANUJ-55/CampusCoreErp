package com.campuscore.submissions_service.entity;



import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "student_submissions",
        uniqueConstraints = @UniqueConstraint(columnNames = {"task_id", "student_id"})
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentSubmission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "task_id", nullable = false)
    private SubmissionTask task;

    @Column(name = "student_id", nullable = false)
    private String studentId;

    @Column(nullable = false)
    private String enrollmentNo;

    private String fileUrl;

    @Column(length = 500)
    private String linkOrNote;

    @Column(nullable = false)
    private LocalDateTime submittedAt;

    @Column(nullable = false)
    private Boolean isLate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private ReviewStatus reviewStatus = ReviewStatus.PENDING;

    private Integer marksObtained;

    @Column(length = 500)
    private String teacherFeedback;
}