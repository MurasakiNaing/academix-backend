package com.academix.lms.model.dto.admin.output;

public record AcademicYearListDto(
		int id,
		String name,
		int intakeMonth,
		int durationInMonths,
		boolean isCurrent
		) {

}
