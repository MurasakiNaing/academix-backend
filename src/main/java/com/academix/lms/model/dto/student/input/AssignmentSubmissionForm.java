package com.academix.lms.model.dto.student.input;

import java.util.List;

import com.academix.lms.consts.enums.UploadType;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssignmentSubmissionForm {

	private Long id;
	
	@NotNull(message = "Assignment ID must be included.")
	private Long assignmentId;
	
	@NotNull(message = "Enrollment ID must be included.")
	private Long enrollmentId;
	
	private List<String> urlLinks;

	@NotNull(message = "Upload type must be specified.")
	private UploadType uploadType;
	
	
}
