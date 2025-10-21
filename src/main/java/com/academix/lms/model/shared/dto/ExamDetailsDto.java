package com.academix.lms.model.shared.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record ExamDetailsDto(
		long examId,
		String title,
		String grade,
		String subjectName,
		String subjectCode,
		LocalDate examDate,
		LocalTime startTime,
		Integer duration
		) {

}
