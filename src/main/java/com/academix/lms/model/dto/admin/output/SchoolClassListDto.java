package com.academix.lms.model.dto.admin.output;

public record SchoolClassListDto(
		long id,
		String name,
		String gradeName,
		String academicYearName,
		String curriculumName,
		boolean isCurrent
		) {
}
