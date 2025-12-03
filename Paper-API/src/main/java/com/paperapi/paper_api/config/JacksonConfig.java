package com.paperapi.paper_api.config;

import com.fasterxml.jackson.core.StreamWriteConstraints;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JacksonConfig {

	@Bean
	public Jackson2ObjectMapperBuilderCustomizer streamWriteConstraintsCustomizer() {
		return builder -> builder.postConfigurer(objectMapper ->
				objectMapper.getFactory().setStreamWriteConstraints(
						StreamWriteConstraints.builder()
								.maxNestingDepth(5000)
								.build()
				)
		);
	}
}

