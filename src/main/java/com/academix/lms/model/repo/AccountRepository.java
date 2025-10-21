package com.academix.lms.model.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.academix.lms.model.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {

	Optional<Account> findByUsername(String username);
}
