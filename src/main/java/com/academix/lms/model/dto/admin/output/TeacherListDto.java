package com.academix.lms.model.dto.admin.output;

import java.util.List;

public record TeacherListDto(
		long id,
		String name,
		String email,
		String phone,
		List<String> subjects
		) {

}
