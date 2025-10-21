package com.academix.lms.model.dto.teacher.output;

import java.time.LocalDate;

public record ResourcePreviewDto(
		Long id,
		String title,
		LocalDate postedDate
		) {

}
