package com.academix.lms.model.shared.dto;

import java.util.List;

public record PaginationResponse <T> (
		List<T> content,
		int pageNo,
		int pageSize,
		int totalPages,
		long count
		) {

}
