package com.academix.lms.service;

import java.util.List;

import com.academix.lms.model.dto.admin.input.AddAcademicYearForm;
import com.academix.lms.model.dto.admin.output.AcademicYearListDto;
import com.academix.lms.model.entity.AcademicYear;
import com.academix.lms.model.shared.dto.AcademicYearDto;

public interface AcademicYearService {

	void addAcademicYear(AddAcademicYearForm form);

	List<AcademicYearDto> getUpcomingYears();
	
	List<AcademicYearListDto> getAcademicYearsList();
	
	AcademicYear findById(int id);

	List<AcademicYearDto> getCurrentAcademicYears();
	
}
