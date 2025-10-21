package com.academix.lms.model.dto.teacher.input;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GradeAssignmentForm {

	private Long submissionId;
	@NotNull
	private Long enrollmentId;
	@NotNull
	private Long assignmentId;
	@NotNull
	private Integer score;
	private String feedback;
}
