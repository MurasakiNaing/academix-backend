package com.academix.lms.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.academix.lms.consts.enums.Role;
import com.academix.lms.model.entity.Account;
import com.academix.lms.model.repo.AccountRepository;

import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Configuration
@PropertySource(value = "classpath:/admin.properties")
@RequiredArgsConstructor
public class AdminAccountInitializer {

	private final AccountRepository accountRepository;
	private final PasswordEncoder encoder;

	@Value("${app.admin.username}")
	private String username;
	@Value("${app.admin.password}")
	private String password;

	@Transactional
	@PostConstruct
	public void initialize() {
		if (accountRepository.count() == 0L) {
			var admin = new Account();
			admin.setUsername(username);
			admin.setPassword(encoder.encode(password));
			admin.setRole(Role.ADMIN);
			admin.setIsActive(true);
			accountRepository.save(admin);
		}
	}

}
