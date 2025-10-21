package com.academix.lms.model.dto.teacher.output;

import java.util.List;

public record GradeTableDto(
		List<ExamBriefDto> exams,
		List<StudentGradeDto> students
		) {

}
