package com.academix.lms.service.impl;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.academix.lms.exception.CurriculumIsReferencedException;
import com.academix.lms.exception.DuplicateCurriculumException;
import com.academix.lms.exception.ResourceNotFoundException;
import com.academix.lms.model.dto.admin.input.AddCurriculumForm;
import com.academix.lms.model.dto.admin.output.CurriculumDto;
import com.academix.lms.model.entity.Curriculum;
import com.academix.lms.model.repo.CurriculumRepository;
import com.academix.lms.model.repo.SubjectRepository;
import com.academix.lms.service.CurriculumService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CurriculumServiceImpl implements CurriculumService {

	private final CurriculumRepository curriculumRepo;
	private final SubjectRepository subjectRepo;
	
	@Override
	public List<CurriculumDto> getCurriculums() {
		return curriculumRepo.findAll().stream().map(c -> mapToDto(c)).toList();
	}

	@Override
	@Transactional
	public void addCurriculum(AddCurriculumForm form) {
		var curriculum = new Curriculum();
		curriculum.setName(form.getName());
		
		// Save Curriculum
		try {
			curriculumRepo.save(curriculum);
		} catch (DataIntegrityViolationException e) {
			throw new DuplicateCurriculumException("Curriculum already exists.");
		}
	}

	@Override
	@Transactional
	public void deleteCurriculum(int id) {
		if(subjectRepo.findSubjectDtoByCurriculumIdAndIsRemovedFalse(id).size() > 0) {
			throw new CurriculumIsReferencedException("You cannot delete curriculum that is being referenced by subjects.");
		}
		curriculumRepo.deleteById(id);
	}

	private CurriculumDto mapToDto(Curriculum curriculum) {
		return new CurriculumDto(curriculum.getId(), curriculum.getName());
	}

	@Override
	public Curriculum findById(int id) {
		return curriculumRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Curriculum does not exists."));
	}
}
