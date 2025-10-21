package com.academix.lms.model.dto.admin.output;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public record AdminExamDetailsDto(
		long id,
		String name,
		String curriculum,
		String subjectCode,
		String subjectName,
		String gradeName,
		LocalDate date,
		LocalTime startTime,
		Integer duration,
		List<ExamClassListDto> examClasses
		) {

}
