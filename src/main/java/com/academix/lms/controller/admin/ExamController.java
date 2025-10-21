package com.academix.lms.controller.admin;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.controller.response.ResourceAddedResponse;
import com.academix.lms.model.dto.admin.input.AddExamForm;
import com.academix.lms.model.dto.admin.output.AddExamMetadata;
import com.academix.lms.model.dto.admin.output.AdminExamDetailsDto;
import com.academix.lms.model.shared.dto.ExamListDto;
import com.academix.lms.model.shared.dto.PaginationResponse;
import com.academix.lms.model.shared.dto.SubjectDto;
import com.academix.lms.service.ExamService;
import com.academix.lms.service.SubjectService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/admin/exam")
public class ExamController {

	private final ExamService examService;
	private final SubjectService subjectService;

	@GetMapping
	public ResponseEntity<PaginationResponse<ExamListDto>> getExamList(
			@RequestParam(defaultValue = "0", required = false) int pageNo,
			@RequestParam(defaultValue = "10", required = false) int pageSize,
			@RequestParam(required = false) Integer gradeId, @RequestParam(required = false) Integer curriculumId, @RequestParam(required = false) String subjectCode,
			@RequestParam(required = false) Integer academicYearId, @RequestParam(required = false) LocalDate from,
			@RequestParam(required = false) LocalDate to, @RequestParam(required = false, defaultValue="true") boolean status) {

		var result = examService.getExamList(pageNo, pageSize, gradeId, curriculumId, academicYearId, subjectCode, from, to, status);

		return ResponseEntity.ok(result);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<AdminExamDetailsDto> examDetails(@PathVariable int id) {
		var details = examService.getExamDetails(id);
		return ResponseEntity.ok(details);
	}

	@PostMapping("/add")
	public ResponseEntity<ResourceAddedResponse> addExam(@RequestBody AddExamForm form) {
		examService.addExam(form);
		return ResponseEntity.ok(new ResourceAddedResponse("Exam added successfully."));
	}

	@GetMapping("/meta")
	public ResponseEntity<AddExamMetadata> getAddExamMetadata() {
		var meta = examService.getAddExamMeta();
		return ResponseEntity.ok(meta);
	}

	@GetMapping("/meta/subject")
	public ResponseEntity<List<SubjectDto>> getSubjectsMeta(@RequestParam int gradeId, @RequestParam int curriculumId) {
		var subjects = subjectService.getSubjectMetadataForAddExam(gradeId, curriculumId);
		return ResponseEntity.ok(subjects);
	}

}
