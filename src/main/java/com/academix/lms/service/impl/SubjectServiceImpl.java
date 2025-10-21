package com.academix.lms.service.impl;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.academix.lms.exception.DuplicateSubjectException;
import com.academix.lms.exception.ResourceNotFoundException;
import com.academix.lms.model.dto.admin.input.AddSubjectForm;
import com.academix.lms.model.dto.admin.output.AddSubjectMetadata;
import com.academix.lms.model.dto.admin.output.SubjectListDto;
import com.academix.lms.model.dto.admin.output.SubjectMetadataDto;
import com.academix.lms.model.dto.admin.output.TeacherRegisterSubjectMetadata;
import com.academix.lms.model.entity.Subject;
import com.academix.lms.model.repo.EnrollmentRepository;
import com.academix.lms.model.repo.SchoolClassRepository;
import com.academix.lms.model.repo.SubjectRepository;
import com.academix.lms.model.repo.TeacherRepoistory;
import com.academix.lms.model.repo.TimetablePeriodRepository;
import com.academix.lms.model.shared.dto.PaginationResponse;
import com.academix.lms.model.shared.dto.SubjectDto;
import com.academix.lms.service.CurriculumService;
import com.academix.lms.service.GradeService;
import com.academix.lms.service.SubjectService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SubjectServiceImpl implements SubjectService {

	private final SubjectRepository repo;
	private final CurriculumService curriculumService;
	private final GradeService gradeService;
	private final SchoolClassRepository classRepo;
	private final TimetablePeriodRepository periodRepo;
	private final TeacherRepoistory teacherRepo;
	private final EnrollmentRepository enrollmentRepo;

	@Override
	public List<SubjectDto> getSubjectsByCurriculum(int id) {
		return repo.findSubjectDtoByCurriculumIdAndIsRemovedFalse(id);
	}

	@Override
	@Transactional
	public void addSubject(AddSubjectForm form) {

		if (repo.existsById(form.getCode())) {
			throw new DuplicateSubjectException("Subject code already exists.");
		}

		var subject = new Subject();
		subject.setCode(form.getCode());
		subject.setName(form.getName());

		// Get curriculum
		var curriculum = curriculumService.findById(form.getCurriculumId());
		subject.setCurriculum(curriculum);

		// Get grade
		var grade = gradeService.findGradeById(form.getGradeId());
		subject.setGrade(grade);

		// Save subject
		repo.save(subject);
	}

	@Override
	public PaginationResponse<SubjectListDto> getAllSubjects(int pageNo, int pageSize) {
		Pageable pageable = PageRequest.of(pageNo, pageSize);
		Page<SubjectListDto> subjects = repo.getAllSubjectList(pageable);
		return new PaginationResponse<SubjectListDto>(subjects.getContent(), pageNo, pageSize, subjects.getTotalPages(),
				subjects.getTotalElements());
	}

	@Override
	@Transactional
	public void removeSubject(String code) {
		if(enrollmentRepo.existsBySubjects_SubjectCode(code) || periodRepo.existsBySubjectCode(code) || teacherRepo.existsBySubjects_Code(code)) {
			var subject = repo.findById(code).orElseThrow(() -> new ResourceNotFoundException("Subject does not exists."));
			subject.setRemoved(true);
		} else {			
			repo.deleteById(code);
		}
	}

	@Override
	public PaginationResponse<SubjectListDto> getSubjectListByCurriculum(int pageNo, int pageSize, int id) {
		Pageable pageable = PageRequest.of(pageNo, pageSize);
		Page<SubjectListDto> subjects = repo.findSubjectListByCurriculumIdAndIsRemovedFalse(id, pageable);
		return new PaginationResponse<SubjectListDto>(subjects.getContent(), pageNo, pageSize, subjects.getTotalPages(),
				subjects.getTotalElements());
	}

	@Override
	public Subject findBySubjectCode(String code) {
		return repo.findById(code).orElseThrow(() -> new ResourceNotFoundException("Subject does not exists."));
	}

	@Override
	public List<SubjectDto> getSubjectMetadataForAddExam(int gradeId, int curriculumId) {
		return repo.findSubjectDtoByGradeIdAndCurriculumId(gradeId, curriculumId);
	}

	@Override
	public AddSubjectMetadata getAddSubjectMetadata() {
		var curriculums = curriculumService.getCurriculums();
		var grades = gradeService.getAllGrades();

		return new AddSubjectMetadata(curriculums, grades);
	}

	@Override
	public Map<String, Map<String, List<SubjectMetadataDto>>> getTeacherRegistrationSubjectMetadata() {
		var allSubjects = repo.findAllSubjectDto();
		var subjects = allSubjects.stream()
				.collect(Collectors.groupingBy(
						TeacherRegisterSubjectMetadata::getGrade,
						Collectors.groupingBy(
							TeacherRegisterSubjectMetadata::getCurriculum,
							Collectors.mapping(
								s -> new SubjectMetadataDto(s.getCode(), s.getName()),
								Collectors.toList()
							)
						)
						));
		return subjects;
	}

	@Override
	public List<SubjectDto> getSubjectsByClass(long id) {
		var sc = classRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Class does not exists."));
		var subjects = repo.findSubjectDtoByCurriculumIdAndIsRemovedFalse(sc.getCurriculum().getId());
		return subjects;
	}

	@Override
	public SubjectDto findSubjectDtoByCode(String code) {
		return repo.findBySubjectCode(code);
	}

	@Override
	public List<SubjectDto> getSubjectsByGradeAndCurriculum(int gradeId, int curriculumId) {
		return repo.findSubjectDtoByGradeIdAndCurriculumId(gradeId, curriculumId);
	}

}
