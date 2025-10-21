package com.academix.lms.model.dto.admin.output;

import java.util.List;

public record TeacherDetailsDto(
		long id,
		String name,
		String email,
		String phone,
		List<String> subjects
	) {

}
