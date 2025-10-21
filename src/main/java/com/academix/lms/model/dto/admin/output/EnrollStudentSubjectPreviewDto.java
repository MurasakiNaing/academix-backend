package com.academix.lms.model.dto.admin.output;

import java.util.List;

import com.academix.lms.model.shared.dto.SubjectDto;

public record EnrollStudentSubjectPreviewDto(
		boolean isFixedSubjects,
		List<SubjectDto> subjects
		) {

}
