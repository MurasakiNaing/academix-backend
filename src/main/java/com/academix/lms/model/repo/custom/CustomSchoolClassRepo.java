package com.academix.lms.model.repo.custom;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.academix.lms.model.entity.SchoolClass;

public interface CustomSchoolClassRepo {

	Page<SchoolClass> findFilteredClass(Integer academicYearId, Integer gradeId, Integer curriculumId,
			Boolean isCurrent, Pageable pageable);
}
