package com.academix.lms.model.repo.custom.impl;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.academix.lms.model.dto.admin.output.GradeListDto;
import com.academix.lms.model.entity.Grade;
import com.academix.lms.model.entity.Grade_;
import com.academix.lms.model.entity.SchoolClass_;
import com.academix.lms.model.repo.custom.CustomGradeRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.JoinType;

@Repository
public class CustomGradeRepositoryImpl implements CustomGradeRepository {

	@PersistenceContext
	private EntityManager em;
	
	@Override
	public List<GradeListDto> findGradesWithClassCount() {
		
		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<GradeListDto> cq = cb.createQuery(GradeListDto.class);
		
		var root = cq.from(Grade.class);
		var join = root.join(Grade_.classes, JoinType.LEFT);
		
		cq.multiselect(root.get(Grade_.id), root.get(Grade_.name), cb.count(join.get(SchoolClass_.id)));
		cq.groupBy(root.get(Grade_.id), root.get(Grade_.name));
		
		return em.createQuery(cq).getResultList();
	}

}
