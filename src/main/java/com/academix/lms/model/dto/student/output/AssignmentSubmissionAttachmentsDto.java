package com.academix.lms.model.dto.student.output;

import java.util.List;

public record AssignmentSubmissionAttachmentsDto(
		long id,
		List<String> fileUrls,
		List<String> linkUrls
		) {

}
