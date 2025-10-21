package com.academix.lms.model.dto.admin.output;

import java.util.List;

import com.academix.lms.model.shared.dto.AcademicYearDto;
import com.academix.lms.model.shared.dto.GradeDto;

public record AddExamMetadata(List<CurriculumDto> curriculums, List<GradeDto> grades,
		List<AcademicYearDto> academicYears) {

}
