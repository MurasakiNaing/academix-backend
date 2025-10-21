package com.academix.lms.service;

import java.util.List;

import com.academix.lms.model.dto.admin.input.AddCurriculumForm;
import com.academix.lms.model.dto.admin.output.CurriculumDto;
import com.academix.lms.model.entity.Curriculum;

public interface CurriculumService {

	List<CurriculumDto> getCurriculums();
	
	void addCurriculum(AddCurriculumForm form);
	
	void deleteCurriculum(int id);
	
	Curriculum findById(int id);
	
}
