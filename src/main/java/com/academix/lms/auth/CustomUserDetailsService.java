package com.academix.lms.auth;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.academix.lms.model.repo.AccountRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

	private final AccountRepository accountRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		var account = accountRepository.findByUsername(username).orElseThrow();
		return User.builder().username(account.getUsername()).password(account.getPassword())
				.roles(account.getRole().name()).disabled(!account.getIsActive()).build();
	}

}
