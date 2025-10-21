package com.academix.lms.model.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.academix.lms.model.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
	
	@Query("SELECT s.profileImage FROM Student s where id = :id")
	String getProfileImageById(long id);

	Student findByEmail(String email);
	
}
