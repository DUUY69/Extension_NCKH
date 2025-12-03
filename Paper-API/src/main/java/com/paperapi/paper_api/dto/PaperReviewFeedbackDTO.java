package com.paperapi.paper_api.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class PaperReviewFeedbackDTO {
	private Long id;
	private String reviewerName;
	private Integer manualScore;
	private String comment;
	private LocalDateTime createdAt;
}

