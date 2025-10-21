package com.academix.lms.model.dto.admin.output;

import java.util.List;
import java.util.Map;

public record TeacherRegistrationSubjectMetadata(
		Map<String, Map<String, List<SubjectMetadataDto>>> subjects
		) {

}
