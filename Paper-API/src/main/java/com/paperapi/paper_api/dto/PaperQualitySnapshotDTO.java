package com.paperapi.paper_api.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class PaperQualitySnapshotDTO {
	private Long id;
	private String aiVersion;
	private Integer overallScore;
	private String summary;
	private String rawPayload;
	private LocalDateTime createdAt;
}

