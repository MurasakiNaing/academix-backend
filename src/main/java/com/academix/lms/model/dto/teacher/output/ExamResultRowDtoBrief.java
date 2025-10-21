package com.academix.lms.model.dto.teacher.output;

public record ExamResultRowDtoBrief(
		long enrollmentId,
	    String studentName,
	    long examId,
	    String examName,
	    Integer score
		) {

}
