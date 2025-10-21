package com.academix.lms.model.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.academix.lms.model.entity.AcademicYear;

public interface AcademicYearRepository extends JpaRepository<AcademicYear, Integer> {

	@Query("""
			SELECT a FROM AcademicYear a
			WHERE a.startYear > :year
			OR (a.startYear = :year AND a.intakeMonth > :month)
			""")
	List<AcademicYear> getUpcomingAcademicYears(@Param("year") int year, @Param("month") int month);
	
	List<AcademicYear> findAllByOrderByIdDesc();
	
	List<AcademicYear> findByisCurrent(boolean isCurrent);
}
