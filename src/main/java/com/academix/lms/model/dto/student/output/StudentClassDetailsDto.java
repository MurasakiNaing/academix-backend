package com.academix.lms.model.dto.student.output;

import java.util.List;

public record StudentClassDetailsDto(
		String subjectName,
		String subjectCode,
		String teacherName,
		List<ClassScheduleDto> schedule
		) {

}
