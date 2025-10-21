package com.academix.lms.model.dto.student.output;

import java.time.LocalDateTime;
import java.util.List;

public record SubmissionDetailsDto(
		String assignmentName,
		String name,
		Integer total,
		Integer score,
		String feedback,
		LocalDateTime deadline,
		LocalDateTime submittedTime,
		LocalDateTime gradedTime,
		List<String> fileUrls,
		List<String> linkUrls
		) {

}
