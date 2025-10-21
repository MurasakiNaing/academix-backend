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
import com.academix.lms.controller.response.ResourceStatusChangedResponse;
import com.academix.lms.model.dto.admin.input.AddClassForm;
import com.academix.lms.model.dto.admin.input.UpdateClassStatusForm;
import com.academix.lms.model.dto.admin.output.AddAcademicYearMetadata;
import com.academix.lms.model.dto.admin.output.SchoolClassInfoDto;
import com.academix.lms.model.dto.admin.output.SchoolClassListDto;
import com.academix.lms.model.shared.dto.PaginationResponse;
import com.academix.lms.service.SchoolClassService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/admin/class")
public class SchoolClassController {

	private final SchoolClassService classService;

	@GetMapping
	ResponseEntity<PaginationResponse<SchoolClassListDto>> getClasses(
			@RequestParam(defaultValue = "0", required = false) int pageNo,
			@RequestParam(defaultValue = "10", required = false) int pageSize,
			@RequestParam(required = false) Integer academicYearId,
			@RequestParam(required = false) Integer gradeId,
			@RequestParam(required = false) Integer curriculumId,
			@RequestParam(defaultValue="true", required = false) Boolean isCurrent
			) {
		return ResponseEntity.ok(classService.getClassList(pageNo, pageSize, academicYearId,  gradeId, curriculumId, isCurrent));
	}
	
	@GetMapping("/{id}")
	ResponseEntity<SchoolClassInfoDto> getClassDetails(@PathVariable long id) {
		var info = classService.getClassDetails(id);
		return ResponseEntity.ok(info);
	}
	
	@PostMapping("/add")
	ResponseEntity<ResourceAddedResponse> addSchoolClass(@RequestBody AddClassForm form) {
		// Add Class
		classService.addClass(form);
		return ResponseEntity.ok(new ResourceAddedResponse("Class added successfully."));
	}
	
	@PostMapping("/status")
	ResponseEntity<ResourceStatusChangedResponse> changeStatus(@RequestBody UpdateClassStatusForm form) {
		classService.changeStatus(form.getId(), form.getIsCurrent());
		return ResponseEntity.ok(new ResourceStatusChangedResponse("Classroom status changed."));
	}

	@DeleteMapping("/delete/{id}")
	ResponseEntity<ResourceRemovedResponse> deleteClass(@PathVariable long id) {
		classService.deleteClass(id);
		return ResponseEntity.ok(new ResourceRemovedResponse("Class deleted successfully."));
	}
	
	@GetMapping("/meta")
	ResponseEntity<AddAcademicYearMetadata> getMetadata() {
		return ResponseEntity.ok(classService.getMetadata());
	}
}
