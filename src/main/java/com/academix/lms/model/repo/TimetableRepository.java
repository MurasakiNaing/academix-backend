package com.academix.lms.model.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.academix.lms.model.entity.Timetable;

public interface TimetableRepository extends JpaRepository<Timetable, Long> {
	
}
