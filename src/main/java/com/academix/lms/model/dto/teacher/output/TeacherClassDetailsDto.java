package com.academix.lms.model.dto.teacher.output;

import java.util.List;

public record TeacherClassDetailsDto(
		String academicYear,
		String className,
		String subjectName,
		String curriculum,
		List<String> classDays
		) {
	
}
