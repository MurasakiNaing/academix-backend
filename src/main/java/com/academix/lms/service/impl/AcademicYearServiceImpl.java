package com.academix.lms.service.impl;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.academix.lms.exception.ResourceNotFoundException;
import com.academix.lms.model.dto.admin.input.AddAcademicYearForm;
import com.academix.lms.model.dto.admin.output.AcademicYearListDto;
import com.academix.lms.model.entity.AcademicYear;
import com.academix.lms.model.repo.AcademicYearRepository;
import com.academix.lms.model.shared.dto.AcademicYearDto;
import com.academix.lms.service.AcademicYearService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AcademicYearServiceImpl implements AcademicYearService {

	private final AcademicYearRepository academicYearRepo;
	
	@Override
	@Transactional
	public void addAcademicYear(AddAcademicYearForm form) {
		var academicYear = new AcademicYear();	
		var startYear = form.getName().split("-")[0];
		
		academicYear.setName(form.getName().concat("_" + Month.of(form.getIntakeMonth())));
		academicYear.setStartYear(Integer.parseInt(startYear));
		academicYear.setIntakeMonth(form.getIntakeMonth());
		academicYear.setDurationInMonths(form.getDurationInMonths());
		academicYear.setCurrent(true);
		
		academicYearRepo.save(academicYear);
	}

	@Override
	public List<AcademicYearDto> getUpcomingYears() {
		var years = academicYearRepo.getUpcomingAcademicYears(LocalDate.now().getYear(), LocalDate.now().getMonthValue());
		return years.stream().map(year -> new AcademicYearDto(year.getId(), year.getName())).toList();
	}

	@Override
	public List<AcademicYearListDto> getAcademicYearsList() {
		return academicYearRepo.findAllByOrderByIdDesc().stream().map(year -> maptToListDto(year)).toList();
	}
	
	@Override
	public AcademicYear findById(int id) {
		return academicYearRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Academic Year does not exist."));
	}

	@Override
	public List<AcademicYearDto> getCurrentAcademicYears() {
		return academicYearRepo.findByisCurrent(true).stream().map(e -> new AcademicYearDto(e.getId(), e.getName())).toList();
	}
	
	private AcademicYearListDto maptToListDto(AcademicYear year) {
		return new AcademicYearListDto(year.getId(), year.getName(), year.getIntakeMonth(), year.getDurationInMonths(), year.isCurrent());
	}
	

}
