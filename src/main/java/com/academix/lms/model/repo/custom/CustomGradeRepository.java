package com.academix.lms.model.repo.custom;

import java.util.List;

import com.academix.lms.model.dto.admin.output.GradeListDto;

public interface CustomGradeRepository {

	List<GradeListDto> findGradesWithClassCount();
	
}
