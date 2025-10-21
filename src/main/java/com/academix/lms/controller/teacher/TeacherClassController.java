package com.academix.lms.controller.teacher;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.model.dto.teacher.output.TeacherClassDetailsDto;
import com.academix.lms.model.dto.teacher.output.TeacherClassDetailsStudentDto;
import com.academix.lms.model.dto.teacher.output.TeacherClassListDto;
import com.academix.lms.service.EnrollmentService;
import com.academix.lms.service.SchoolClassService;
import com.academix.lms.service.TeacherService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/teacher/classes")
public class TeacherClassController {

	private final SchoolClassService schoolClassService;
	private final TeacherService teacherService;
	private final EnrollmentService enrollmentService;
	
	@GetMapping
	ResponseEntity<List<TeacherClassListDto>> getClassList(@RequestParam(required = false, defaultValue = "true") Boolean isCurrent, @RequestParam(required = false) String curriculum) {
		var teacherEmail = SecurityContextHolder.getContext().getAuthentication().getName();
		var teacherId = teacherService.findTeacherIdByEmail(teacherEmail);
		return ResponseEntity.ok(schoolClassService.getClassListByTeacher(teacherId, isCurrent, curriculum));
	}
	
	@GetMapping("/{id}/{subjectCode}")
	ResponseEntity<TeacherClassDetailsDto> getClassDetaills(@PathVariable long id, @PathVariable String subjectCode) {
		var teacherEmail = SecurityContextHolder.getContext().getAuthentication().getName();
		var teacherId = teacherService.findTeacherIdByEmail(teacherEmail);
		return ResponseEntity.ok(schoolClassService.getTeacherClassDetails(id, teacherId, subjectCode));
	}
	
	@GetMapping("/{id}/{subjectCode}/students")
	ResponseEntity<List<TeacherClassDetailsStudentDto>> getStudents(@PathVariable long id, @PathVariable String subjectCode) {
		var res = enrollmentService.getStudetnsBySubjectAndClass(id, subjectCode);
		return ResponseEntity.ok(res);
	}
	
}
