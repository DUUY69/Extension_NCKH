package com.paperapi.paper_api.dto;

import com.paperapi.paper_api.entity.PaperStatus;
import lombok.Data;

@Data
public class UpdatePaperStatusRequest {
	private PaperStatus status;
	private String reviewer;
	private String note;
}

