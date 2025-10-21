package com.academix.lms.controller.admin;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.controller.response.ResourceAddedResponse;
import com.academix.lms.model.dto.admin.input.EnrollStudentForm;
import com.academix.lms.model.dto.admin.output.EnrollStudentSubjectPreviewDto;
import com.academix.lms.service.EnrollmentService;
import com.academix.lms.service.GradeService;
import com.academix.lms.service.SubjectService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/admin/enrollment")
public class EnrollmentController {

	private final EnrollmentService enrollmentService;
	private final SubjectService subjectService;
	private final GradeService gradeService;
	
	ResponseEntity<ResourceAddedResponse> enrollStudent(@RequestBody EnrollStudentForm form) {
		enrollmentService.enrollStudent(form);
		return ResponseEntity.ok(new ResourceAddedResponse("Student enrolled successfuly."));
	}
	
	@GetMapping("/meta/subjects")
	ResponseEntity<EnrollStudentSubjectPreviewDto> getEnrollmentSubjectMeta(@RequestParam int gradeId, @RequestParam int curriculumId) {
		var subjectList = subjectService.getSubjectsByGradeAndCurriculum(gradeId, curriculumId);
		var isFixedSubject = gradeService.isSubjectsFixed(gradeId);
		return ResponseEntity.ok(new EnrollStudentSubjectPreviewDto(isFixedSubject, subjectList));
	}
	
}
