package com.academix.lms.model.shared.dto;

public record UserClassesDto(
		long classId,
		String academicYear,
		String className,
		String subjectCode,
		String subjectName,
		String curriculum
		) {
}
