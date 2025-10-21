package com.academix.lms.model.dto.admin.output;

import java.util.List;

public record CurrentEnrollmentDto(
		String className,
		String gradeName,
		String academicYear,
		String curriculum,
		List<SubjectRecordDto> subjects
		) {

}
