package com.academix.lms.model.repo.custom.impl;

import java.time.LocalDate;
import java.util.ArrayList;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.academix.lms.model.entity.AcademicYear_;
import com.academix.lms.model.entity.Curriculum_;
import com.academix.lms.model.entity.Exam;
import com.academix.lms.model.entity.Exam_;
import com.academix.lms.model.entity.Grade_;
import com.academix.lms.model.entity.SchoolClass_;
import com.academix.lms.model.entity.Subject_;
import com.academix.lms.model.repo.custom.CustomExamRepo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@Repository
public class CustomExamRepoImpl implements CustomExamRepo {

	@PersistenceContext
	private EntityManager em;

	@Override
	public Page<Exam> getExamList(Integer gradeId, Integer curriculumId, Integer academicYearId, String subjectCode, LocalDate from, LocalDate to, boolean status,
			Pageable pageable) {
		
		var cb = em.getCriteriaBuilder();
		var cq = cb.createQuery(Exam.class);
		var root = cq.from(Exam.class);

		var predicates = getPredicates(cb, root, gradeId, curriculumId, academicYearId, subjectCode, from, to, status);

		cq.where(predicates);

		var query = em.createQuery(cq);
		query.setFirstResult((int) pageable.getOffset());
		query.setMaxResults(pageable.getPageSize());

		var content = query.getResultList();

		long count = countQuery(cb, gradeId, curriculumId, academicYearId, subjectCode, from, to, status);

		return new PageImpl<Exam>(content, pageable, count);
	}

	private Long countQuery(CriteriaBuilder cb, Integer gradeId, Integer curriculumId, Integer academicYearId, String subjectCode, LocalDate from, LocalDate to, boolean status) {

		var cq = cb.createQuery(Long.class);
		var root = cq.from(Exam.class);
		cq.select(cb.count(root.get(Exam_.id))).where(getPredicates(cb, root, gradeId, curriculumId, academicYearId, subjectCode, from, to, status));

		return em.createQuery(cq).getSingleResult();
	}

	private Predicate[] getPredicates(CriteriaBuilder cb, Root<Exam> root, Integer gradeId, Integer curriculumId, Integer academicYearId, String subjectCode,
			LocalDate from, LocalDate to, boolean status) {

		var predicates = new ArrayList<Predicate>();		
		
		if (gradeId != null) {
			var gradeJoin = root.join(Exam_.grade);
			predicates.add(cb.equal(gradeJoin.get(Grade_.id), gradeId));
		}
		
		if(academicYearId != null || curriculumId != null) {
			var classJoin = root.join(Exam_.classes);
			if(academicYearId != null) {
				predicates.add(cb.equal(classJoin.get(SchoolClass_.academicYear).get(AcademicYear_.id), academicYearId));				
			}
			
			if(curriculumId != null){
				predicates.add(cb.equal(classJoin.get(SchoolClass_.curriculum).get(Curriculum_.id), curriculumId));
			}
		}

		if (subjectCode != null) {
			predicates.add(cb.equal(root.get(Exam_.subject).get(Subject_.code), subjectCode));
		}

		if (from != null) {
			predicates.add(cb.greaterThanOrEqualTo(root.get(Exam_.date), from));
		}
		
		if(to != null) {
			predicates.add(cb.lessThan(root.get(Exam_.date), to.plusDays(1)));
		}
		
		if(status) {
			predicates.add(cb.greaterThanOrEqualTo(root.get(Exam_.date), LocalDate.now()));
		} else {
			predicates.add(cb.lessThan(root.get(Exam_.date), LocalDate.now().plusDays(1)));
		}

		return predicates.stream().toArray((size) -> new Predicate[size]);
	}

}
