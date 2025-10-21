package com.academix.lms.model.dto.admin.output;

import java.util.List;

public record TeacherAssignedClasssDto(
		String grade,
		String className,
		List<String> subjects
		) {

}
