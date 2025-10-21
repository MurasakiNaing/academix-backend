package com.academix.lms.model.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.academix.lms.model.entity.Grade;
import com.academix.lms.model.repo.custom.CustomGradeRepository;

public interface GradeRepository extends JpaRepository<Grade, Integer>, CustomGradeRepository {

	@Query("SELECt g.isFixedSubjects FROM Grade g where g.id = :id")
	boolean findIsFixedSubjectsById(int id);
	
}
