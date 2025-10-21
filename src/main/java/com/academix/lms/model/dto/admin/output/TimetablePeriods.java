package com.academix.lms.model.dto.admin.output;

import java.util.Map;

public record TimetablePeriods(
		Map<String, Map<String, TimetablePeriodDto>> periods
		) {

}
