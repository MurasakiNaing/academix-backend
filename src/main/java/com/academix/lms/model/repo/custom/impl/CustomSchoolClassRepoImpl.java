package com.academix.lms.model.repo.custom.impl;

import java.util.ArrayList;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import com.academix.lms.model.entity.AcademicYear_;
import com.academix.lms.model.entity.Curriculum_;
import com.academix.lms.model.entity.Grade_;
import com.academix.lms.model.entity.SchoolClass;
import com.academix.lms.model.entity.SchoolClass_;
import com.academix.lms.model.repo.custom.CustomSchoolClassRepo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

public class CustomSchoolClassRepoImpl implements CustomSchoolClassRepo {

	@PersistenceContext
	private EntityManager em;

	@Override
	public Page<SchoolClass> findFilteredClass(Integer academicYearId, Integer gradeId, Integer curriculumId,
			Boolean isCurrent, Pageable pageable) {

		var cb = em.getCriteriaBuilder();
		var cq = cb.createQuery(SchoolClass.class);
		var root = cq.from(SchoolClass.class);

		var predicates = getPredicates(academicYearId, gradeId, curriculumId, isCurrent, cb, root);

		cq.where(predicates);

		var query = em.createQuery(cq);
		query.setFirstResult((int) pageable.getOffset());
		query.setMaxResults(pageable.getPageSize());

		var content = query.getResultList();

		long count = getFilteredClassCount(cb, academicYearId, gradeId, curriculumId, isCurrent);

		return new PageImpl<>(content, pageable, count);
	}

	private Long getFilteredClassCount(CriteriaBuilder cb, Integer academicYearId, Integer gradeId,
			Integer curriculumId, Boolean isCurrent) {
		// Count Query
		var countQuery = cb.createQuery(Long.class);
		var countRoot = countQuery.from(SchoolClass.class);
		countQuery.select(cb.count(countRoot))
				.where(getPredicates(academicYearId, gradeId, curriculumId, isCurrent, cb, countRoot));
		return em.createQuery(countQuery).getSingleResult();
	}

	private Predicate[] getPredicates(Integer academicYearId, Integer gradeId, Integer curriculumId, Boolean isCurrent,
			CriteriaBuilder cb, Root<SchoolClass> root) {

		var academicYearJoin = root.join(SchoolClass_.academicYear, JoinType.LEFT);
		var gradeJoin = root.join(SchoolClass_.grade, JoinType.LEFT);
		var curriculumJoin = root.join(SchoolClass_.curriculum, JoinType.LEFT);

		var params = new ArrayList<Predicate>();

		if (academicYearId != null) {
			params.add(cb.equal(academicYearJoin.get(AcademicYear_.id), academicYearId));
		}

		if (gradeId != null) {
			params.add(cb.equal(gradeJoin.get(Grade_.id), gradeId));
		}

		if (curriculumId != null) {
			params.add(cb.equal(curriculumJoin.get(Curriculum_.id), curriculumId));
		}

		if (isCurrent != null) {
			params.add(cb.equal(root.get(SchoolClass_.isCurrent), isCurrent));
		}

		return params.toArray(size -> new Predicate[size]);
	}

}
