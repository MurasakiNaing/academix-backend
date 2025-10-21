package com.academix.lms.model.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.academix.lms.model.dto.teacher.output.TopicDtoInter;
import com.academix.lms.model.entity.Topic;

public interface TopicRepository extends JpaRepository<Topic, Long> {

	@Query("SELECT t.id AS id, t.name AS name FROM Topic t WHERE t.id = :id")
	Optional<TopicDtoInter> findById(long id);
	
	List<Topic> findBySchoolClassIdAndSubjectCode(long schoolClassId, String subjectCode);
	
}
