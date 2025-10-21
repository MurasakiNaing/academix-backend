package com.academix.lms.model.dto.teacher.output;

public record ExamResultRowDto(
		long enrollmentId,
		String studentName,
		Long examResultId,
		Integer score,
		String feedback
		) {

}
