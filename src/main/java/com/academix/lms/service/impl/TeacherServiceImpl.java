package com.academix.lms.service.impl;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.academix.lms.consts.enums.Role;
import com.academix.lms.exception.AppBusinessException;
import com.academix.lms.exception.ResourceNotFoundException;
import com.academix.lms.model.dto.admin.input.TeacherRegisterForm;
import com.academix.lms.model.dto.admin.output.TeacherListDto;
import com.academix.lms.model.dto.admin.output.TeacherMetadataDto;
import com.academix.lms.model.entity.Account;
import com.academix.lms.model.entity.Subject;
import com.academix.lms.model.entity.Teacher;
import com.academix.lms.model.repo.AccountRepository;
import com.academix.lms.model.repo.SubjectRepository;
import com.academix.lms.model.repo.TeacherRepoistory;
import com.academix.lms.model.repo.TimetablePeriodRepository;
import com.academix.lms.model.shared.dto.PaginationResponse;
import com.academix.lms.model.shared.dto.UserDashboardDto;
import com.academix.lms.service.TeacherService;

import lombok.RequiredArgsConstructor;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class TeacherServiceImpl implements TeacherService {

	private final AccountRepository accountRepo;
	private final SubjectRepository subjectRepo;
	private final TeacherRepoistory teacherRepo;
	private final PasswordEncoder encoder;
	private final TimetablePeriodRepository periodRepo;
	
	@Override
	@Transactional
	public void registerTeacher(TeacherRegisterForm form) {
		// Create Teacher entity with basic information
		var teacher = form.toTeacher();
		
		// If email is not unique throw exception
		if(accountRepo.findByUsername(form.getEmail()).isPresent()) {
			throw new AppBusinessException("Email already exists.");
		}
		
		var subjectList = new ArrayList<Subject>();
		// Set subjects to teacher
		for(var subjectCode: form.getSubjectCodes()) {
			var subject = subjectRepo.findById(subjectCode).orElseThrow(() -> new ResourceNotFoundException("Subject does not exists."));
			subjectList.add(subject);
		}
		// Set Subjects to Teacher
		teacher.setSubjects(subjectList);
		
		// Create Account entity
		var account = new Account();
		account.setUsername(teacher.getEmail());
		account.setPassword(encoder.encode("defaultPassword##"));
		account.setRole(Role.TEACHER);
		account.setIsActive(true);
		
		// Save Account
		account = accountRepo.save(account);
		
		// Set account to teacher
		teacher.setAccount(account);
		
		// Save Teacher
		teacherRepo.save(teacher);
	}

	@Override
	public String getProfileImageById(long id) {
		return teacherRepo.getProfileImageById(id);
	}

	@Override
	public PaginationResponse<TeacherListDto> getTeachers(int pageNo, int pageSize, String subjectCode) {
		var pageable = PageRequest.of(pageNo, pageSize);
		if(subjectCode != null) {
			var teachers = teacherRepo.findTeacherListBySubjects_Code(subjectCode, pageable);
			var content = teachers.getContent();
			return new PaginationResponse<TeacherListDto>(content, pageNo, pageSize, teachers.getTotalPages(), teachers.getTotalElements());
		} else {
			var teachers = teacherRepo.findAll(pageable);
			var content = teachers.getContent().stream().map(t -> mapToListDto(t)).toList();
			return new PaginationResponse<TeacherListDto>(content, pageNo, pageSize, teachers.getTotalPages(), teachers.getTotalElements());
		}
	}

	private TeacherListDto mapToListDto(Teacher entity) {
		List<String> subjects = entity.getSubjects().stream().map(s -> s.getCode().concat("-").concat(s.getName())).toList();
		return new TeacherListDto(entity.getId(), entity.getName(), entity.getEmail(), entity.getPhone(), subjects);
	}

	@Override
	public List<TeacherMetadataDto> getTeachersBySubject(String code) {
		var teachers = teacherRepo.findBySubjects_Code(code);
		var meta = teachers.stream().map(t -> new TeacherMetadataDto(t.getId(), t.getName())).toList();
		return meta;
	}

	@Override
	public UserDashboardDto getDashboardData(String email) {
		var teacher = teacherRepo.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("Teacher does not exists."));
		var classes = periodRepo.findClassesByTeacherId(teacher.getId());
		var upcomingPeriods = periodRepo.findUpcomingPeriodsOfTeacher(teacher.getId(), LocalDate.now().getDayOfWeek(), LocalTime.now());
		return new UserDashboardDto(classes, upcomingPeriods);
	}

	@Override
	public Long findTeacherIdByEmail(String email) {
		var teacher = teacherRepo.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("Teacher not found."));
		return teacher.getId();
	}
	
}
