package com.paperapi.paper_api.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "paper_review_feedback")
@Data
public class PaperReviewFeedback {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "paper_id", nullable = false)
	private Paper paper;

	@Column(name = "reviewer_name")
	private String reviewerName;

	@Column(name = "manual_score")
	private Integer manualScore;

	@Column(name = "comment", columnDefinition = "TEXT")
	private String comment;

	@CreationTimestamp
	@Column(name = "created_at", updatable = false)
	private LocalDateTime createdAt;
}

