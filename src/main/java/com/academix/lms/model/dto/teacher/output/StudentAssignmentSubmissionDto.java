package com.academix.lms.model.dto.teacher.output;

import java.time.LocalDateTime;

public record StudentAssignmentSubmissionDto(
		Long id,
		Long enrollmentId,
		String name,
		Integer score,
		String feedback,
		LocalDateTime submittedTime
		) {

}
