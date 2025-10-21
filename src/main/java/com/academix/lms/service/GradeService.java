package com.academix.lms.service;

import java.util.List;

import com.academix.lms.model.dto.admin.input.AddGradeForm;
import com.academix.lms.model.dto.admin.output.GradeListDto;
import com.academix.lms.model.entity.Grade;
import com.academix.lms.model.shared.dto.GradeDto;

public interface GradeService {

	void addGrade(AddGradeForm form);

	List<GradeDto> getAllGrades();
	
	List<GradeListDto> getGradesList();
	
	Grade findGradeById(int id);
	
	boolean isSubjectsFixed(int id);
}
