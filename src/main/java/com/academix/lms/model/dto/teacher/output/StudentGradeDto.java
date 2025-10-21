package com.academix.lms.model.dto.teacher.output;

import java.util.List;

public record StudentGradeDto(
		long enrollmentId,
		String studentName,
		List<ExamGradeDto> grades
		) {
}
