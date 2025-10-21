package com.academix.lms.model.dto.teacher.output;

import java.util.List;

import com.academix.lms.model.shared.dto.ExamDetailsDto;

public record TeacherExamsDetails(
		ExamDetailsDto examDetails,
		List<ExamResultRowDto> students
		) {

}
