package com.academix.lms.model.shared.dto;

import java.util.List;

public record UserDashboardDto(
		List<UserClassesDto> classes,
		List<UpcomingPeriodDto> upcomingPeriods
		) {

}
