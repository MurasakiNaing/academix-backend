package com.academix.lms.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.academix.lms.exception.ResourceNotFoundException;
import com.academix.lms.model.dto.admin.input.AddGradeForm;
import com.academix.lms.model.dto.admin.output.GradeListDto;
import com.academix.lms.model.entity.Grade;
import com.academix.lms.model.repo.GradeRepository;
import com.academix.lms.model.shared.dto.GradeDto;
import com.academix.lms.service.GradeService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GradeServiceImpl implements GradeService {
	
	private final GradeRepository gradeRepo;
	
	@Override
	@Transactional
	public void addGrade(AddGradeForm form) {
		var grade = new Grade();
		grade.setName(form.getName());
		gradeRepo.save(grade);
	}

	@Override
	public List<GradeDto> getAllGrades() {
		return gradeRepo.findAll().stream().map(grade -> new GradeDto(grade.getId(), grade.getName())).toList();
	}

	@Override
	public List<GradeListDto> getGradesList() {
		return gradeRepo.findGradesWithClassCount();
	}

	@Override
	public Grade findGradeById(int id) {
		return gradeRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Grade does not exist."));
	}

	@Override
	public boolean isSubjectsFixed(int id) {
		return gradeRepo.findIsFixedSubjectsById(id);
	}

}
