package com.academix.lms.model.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.academix.lms.model.entity.Curriculum;

public interface CurriculumRepository extends JpaRepository<Curriculum, Integer> {

}
