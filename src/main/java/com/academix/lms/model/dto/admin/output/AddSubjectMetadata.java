package com.academix.lms.model.dto.admin.output;

import java.util.List;

import com.academix.lms.model.shared.dto.GradeDto;

public record AddSubjectMetadata(
		List<CurriculumDto> curriculums,
		List<GradeDto> grades
		) {

}
