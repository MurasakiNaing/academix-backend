package com.academix.lms.model.dto.teacher.output;

import java.time.LocalDateTime;

public record AssignmentPreviewDto(
		Long id,
		String title,
		LocalDateTime deadline
		) {

}
