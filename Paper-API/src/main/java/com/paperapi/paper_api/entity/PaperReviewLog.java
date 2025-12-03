package com.paperapi.paper_api.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "paper_review_log")
@Data
public class PaperReviewLog {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "paper_id", nullable = false)
	private Paper paper;

	@Column(name = "reviewer_name")
	private String reviewerName;

	@Column(name = "note", columnDefinition = "TEXT")
	private String note;

	@Enumerated(EnumType.STRING)
	@Column(name = "old_status", length = 20)
	private PaperStatus oldStatus;

	@Enumerated(EnumType.STRING)
	@Column(name = "new_status", length = 20)
	private PaperStatus newStatus;

	@CreationTimestamp
	@Column(name = "created_at", updatable = false)
	private LocalDateTime createdAt;
}

