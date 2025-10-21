package com.academix.lms.model.dto.admin.output;

import java.util.List;

import com.academix.lms.model.shared.dto.AcademicYearDto;
import com.academix.lms.model.shared.dto.GradeDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddAcademicYearMetadata {

	List<GradeDto> grades;
	List<AcademicYearDto> academicYears;
	List<CurriculumDto> curriculums;
	
}
