package com.academix.lms.model.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.academix.lms.model.entity.ExamResult;

public interface ExamResultRepository extends JpaRepository<ExamResult, Long> {

}
