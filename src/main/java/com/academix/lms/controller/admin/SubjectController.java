package com.academix.lms.controller.admin;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.academix.lms.controller.response.ResourceAddedResponse;
import com.academix.lms.controller.response.ResourceRemovedResponse;
import com.academix.lms.model.dto.admin.input.AddSubjectForm;
import com.academix.lms.model.dto.admin.output.AddSubjectMetadata;
import com.academix.lms.model.dto.admin.output.SubjectListDto;
import com.academix.lms.model.shared.dto.PaginationResponse;
import com.academix.lms.service.SubjectService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/admin/subjects")
public class SubjectController {

	private final SubjectService subjectService;

	@GetMapping
	ResponseEntity<PaginationResponse<SubjectListDto>> getAllSubjects(
			@RequestParam(defaultValue = "0", required = false) int pageNo,
			@RequestParam(defaultValue = "10", required = false) int pageSize,
			@RequestParam(required = false) Integer curriculumId) {
		PaginationResponse<SubjectListDto> res;
		if(curriculumId != null) {
			res = subjectService.getSubjectListByCurriculum(pageNo, pageSize, curriculumId);
		} else {			
			res = subjectService.getAllSubjects(pageNo, pageSize);
		}
		return ResponseEntity.ok(res);
	}

	@PostMapping("/add")
	ResponseEntity<ResourceAddedResponse> addSubject(@RequestBody AddSubjectForm form) {
		subjectService.addSubject(form);
		return ResponseEntity.ok(new ResourceAddedResponse("Subject added successfully."));
	}

	@DeleteMapping("/delete/{code}")
	ResponseEntity<ResourceRemovedResponse> removeSubject(@PathVariable String code) {
		subjectService.removeSubject(code);
		return ResponseEntity.ok(new ResourceRemovedResponse("Subject removed successfully."));
	}
	
	@GetMapping("/meta")
	ResponseEntity<AddSubjectMetadata> getAddSubjectMetadata() {
		var meta = subjectService.getAddSubjectMetadata();
		return ResponseEntity.ok(meta);
	}

}
