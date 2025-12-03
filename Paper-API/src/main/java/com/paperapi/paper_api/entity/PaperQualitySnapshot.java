package com.paperapi.paper_api.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "paper_quality_snapshot")
@Data
public class PaperQualitySnapshot {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "paper_id", nullable = false)
	private Paper paper;

	@Column(name = "ai_version")
	private String aiVersion;

	@Column(name = "overall_score")
	private Integer overallScore;

	@Column(name = "summary", columnDefinition = "TEXT")
	private String summary;

	@Column(name = "raw_payload", columnDefinition = "TEXT")
	private String rawPayload;

	@CreationTimestamp
	@Column(name = "created_at", updatable = false)
	private LocalDateTime createdAt;
}

