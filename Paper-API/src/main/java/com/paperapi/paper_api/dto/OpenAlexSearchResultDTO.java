package com.paperapi.paper_api.dto;

import lombok.Data;

import java.util.List;

@Data
public class OpenAlexSearchResultDTO {
	private String doi;
	private String title;
	private Integer publicationYear;
	private Long citationCount;
	private List<String> authors;
	private List<String> concepts;
}

