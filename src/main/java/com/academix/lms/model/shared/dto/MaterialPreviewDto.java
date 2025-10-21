package com.academix.lms.model.shared.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record MaterialPreviewDto(
		Long id,
		String title,
		String type,
		Long topicId,
		LocalDate postedDate,
		LocalDateTime deadline
		) {

}
