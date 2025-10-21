package com.academix.lms.model.dto.admin.output;

import java.util.List;

import com.academix.lms.model.shared.dto.ExamListDto;

public record SchoolClassInfoDto(
		SchoolClassListDto schoolClass,
		List<StudentListDto> enrolledStudents,
		List<ExamListDto> exams
		) {
	
}
