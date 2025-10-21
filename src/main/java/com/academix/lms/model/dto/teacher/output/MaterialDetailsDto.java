package com.academix.lms.model.dto.teacher.output;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record MaterialDetailsDto(
		Long id,
		String title,
		String type,
		Long topicId,
		String topicName,
		String description,
		LocalDate postedDate,
		LocalDateTime deadline,
		List<String> fileUrls,
		List<String> linkUrls,
		Integer points,
		Boolean isGraded
		) {

}
