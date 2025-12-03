package com.paperapi.paper_api.dto;

import lombok.Data;

@Data
public class CreateReviewFeedbackRequest {
	private String reviewer;
	private Integer manualScore;
	private String comment;
}

