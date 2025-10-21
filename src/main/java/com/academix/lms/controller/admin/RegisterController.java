package com.academix.lms.controller.admin;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.controller.response.RegisterResponse;
import com.academix.lms.model.dto.admin.input.StudentRegisterForm;
import com.academix.lms.model.dto.admin.input.TeacherRegisterForm;
import com.academix.lms.model.dto.admin.output.RegistrationMetadataDto;
import com.academix.lms.model.dto.admin.output.StudentRegisterClassMetadataDto;
import com.academix.lms.model.dto.admin.output.SubjectMetadataDto;
import com.academix.lms.model.shared.dto.SubjectDto;
import com.academix.lms.service.AcademicYearService;
import com.academix.lms.service.GradeService;
import com.academix.lms.service.SchoolClassService;
import com.academix.lms.service.StudentService;
import com.academix.lms.service.SubjectService;
import com.academix.lms.service.TeacherService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/admin/register")
public class RegisterController {

	private final StudentService studentService;
	private final TeacherService teacherService;
	private final AcademicYearService academicService;
	private final GradeService gradeService;
	private final SubjectService subjectService;
	private final SchoolClassService classService;

	@PostMapping("/student")
	ResponseEntity<RegisterResponse> registerStudent(@RequestBody StudentRegisterForm form) {
		// Register and Enroll Student
		studentService.registerStudent(form);
		
		return ResponseEntity.ok(new RegisterResponse("Student Registered Successfully."));
	}

	@PostMapping("/teacher")
	ResponseEntity<RegisterResponse> registerTeacher(@RequestBody TeacherRegisterForm form) {
		// Register Student
		teacherService.registerTeacher(form);

		return ResponseEntity.ok(new RegisterResponse("Teacher Registered Successfully."));
	}
	
	@GetMapping("/student/meta")
	ResponseEntity<RegistrationMetadataDto> registrationMetadata() {
		var grades = gradeService.getAllGrades();
		var academicYears = academicService.getUpcomingYears();
		var metaDataDto = new RegistrationMetadataDto(grades, academicYears);
		return ResponseEntity.ok(metaDataDto);
	}
	
	@GetMapping("/student/meta/class")
	ResponseEntity<List<StudentRegisterClassMetadataDto>> classMetadata(@RequestParam("yearId") int academicYearId, int gradeId, int curriculumId) {
		var schoolClass = classService.findClassByAcademicYearAndId(academicYearId, gradeId, curriculumId);
		return ResponseEntity.ok(schoolClass);
	}
	
	@GetMapping("/meta")
	ResponseEntity<List<SubjectDto>> availableSubjectsForCurriculum(@RequestParam int curriculumId) {
		var subjects = subjectService.getSubjectsByCurriculum(curriculumId);
		return ResponseEntity.ok(subjects);
	}
	
	@GetMapping("/meta/subjects")
	ResponseEntity<Map<String, Map<String, List<SubjectMetadataDto>>> > getSubjectMetadataTeacherRegistration() {
		var subjects = subjectService.getTeacherRegistrationSubjectMetadata();
		return ResponseEntity.ok(subjects);
	}

}
