package com.paperapi.paper_api.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "crawl_history")
@Data
public class CrawlHistory {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String doi;

	private String query;

	@Enumerated(EnumType.STRING)
	@Column(length = 40, nullable = false)
	private CrawlSource source;

	@Column(name = "is_success")
	private boolean success;

	@Column(name = "error_message", columnDefinition = "TEXT")
	private String errorMessage;

	@Lob
	@Column(name = "raw_payload")
	private String rawPayload;

	@CreationTimestamp
	@Column(name = "created_at", updatable = false)
	private LocalDateTime createdAt;
}

