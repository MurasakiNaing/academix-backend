package com.academix.lms.model.dto.admin.output;

import java.time.LocalDate;
import java.util.List;

public record StudentDetailsDto(
		long id,
		String name,
		LocalDate dob,
		String email,
		String phone,
		String address,
		CurrentEnrollmentDto currentEnrollment,
		List<PreviousEnrollmentListDto> previousEnrollments,
		boolean isActive
		) {

}
