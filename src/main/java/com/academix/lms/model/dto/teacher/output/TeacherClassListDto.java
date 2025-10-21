package com.academix.lms.model.dto.teacher.output;

public record TeacherClassListDto(
		long classId,
		String academicYear,
		String className,
		String subjectCode,
		String subjectName,
		String curriculum,
		Long studentCount
		) {

}
