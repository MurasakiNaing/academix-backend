package com.academix.lms.model.shared.dto;

import com.academix.lms.consts.enums.Role;

public record AccountDto(
		long id,
		String username,
		String password,
		Role role,
		boolean isActive
		) {

}
