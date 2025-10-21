package com.academix.lms.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.academix.lms.consts.enums.Role;
import com.academix.lms.exception.DuplicateUserException;
import com.academix.lms.exception.ResourceNotFoundException;
import com.academix.lms.model.dto.admin.input.StudentRegisterForm;
import com.academix.lms.model.dto.admin.output.StudentDetailsDto;
import com.academix.lms.model.dto.admin.output.StudentListDto;
import com.academix.lms.model.entity.Account;
import com.academix.lms.model.entity.Student;
import com.academix.lms.model.repo.AccountRepository;
import com.academix.lms.model.repo.StudentRepository;
import com.academix.lms.model.shared.dto.PaginationResponse;
import com.academix.lms.service.EnrollmentService;
import com.academix.lms.service.StudentService;

import lombok.RequiredArgsConstructor;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

	private final AccountRepository accountRepo;
	private final StudentRepository studentRepo;
	private final EnrollmentService enrollmentSerivce;

	private final PasswordEncoder encoder;

	@Override
	public StudentDetailsDto findById(long id) {
		var student = studentRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Student does not exists"));

		var isAccountActive = accountRepo.findByUsername(student.getEmail()).get().getIsActive();
		var currentEnrollment = enrollmentSerivce.getCurrentEnrollmentDetails(id);
		var previousEnrollments = enrollmentSerivce.getPreviousEnrollments(id);
		var studentDto = new StudentDetailsDto(student.getId(), student.getName(), student.getDob(), student.getEmail(),
				student.getPhone(), student.getAddress(), currentEnrollment, previousEnrollments, isAccountActive);
		return studentDto;
	}

	@Override
	@Transactional
	public void registerStudent(StudentRegisterForm form) {

		// Create Student Entity
		var student = Student.builder().name(form.getName()).dob(form.getDob()).email(form.getEmail())
				.phone(form.getPhone()).address(form.getAddress()).build();

		// If email is not unique throw exception
		if (accountRepo.findByUsername(form.getEmail()).isPresent()) {
			throw new DuplicateUserException("User already exists with given email.");
		}

		// Create Account Entity
		var account = new Account();
		account.setUsername(student.getEmail());
		account.setPassword(encoder.encode("defaultPassword##"));
		account.setRole(Role.STUDENT);
		account.setIsActive(true);

		// Register Account
		account = accountRepo.save(account);
		student.setAccount(account);

		student = studentRepo.save(student);

		// Enroll Student.
		enrollmentSerivce.enrollStudent(form, student);
	}

	@Override
	public PaginationResponse<StudentListDto> getAllStudents(int pageNo, int pageSize) {
		Pageable pageable = PageRequest.of(pageNo, pageSize);
		Page<Student> students = studentRepo.findAll(pageable);
		List<StudentListDto> content = students.getContent().stream().map(s -> mapToListDto(s))
				.collect(Collectors.toList());
		return new PaginationResponse<StudentListDto>(content, pageNo, pageSize, students.getTotalPages(),
				students.getTotalElements());
	}

	@Override
	public String getProfileImageById(long id) {
		return studentRepo.getProfileImageById(id);
	}

	private StudentListDto mapToListDto(Student s) {
		return new StudentListDto(s.getId(), s.getName(), s.getEmail(), s.getPhone());
	}

}
