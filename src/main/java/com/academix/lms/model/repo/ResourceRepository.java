package com.academix.lms.model.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.academix.lms.model.dto.teacher.output.ResourcePreviewDto;
import com.academix.lms.model.dto.teacher.output.ResourceTopicDto;
import com.academix.lms.model.entity.Resource;

public interface ResourceRepository extends JpaRepository<Resource, Long> {

	@Query("""
			SELECT new com.academix.lms.model.dto.teacher.output.ResourcePreviewDto(
				r.id,
				r.title,
				r.postedDate
			)
			FROM Resource r
			WHERE r.schoolClass.id = :classId AND r.subject.code = :subjectCode
			""")
	List<ResourcePreviewDto> getResourcePreviewForSubject(long classId, String subjectCode);
	
	List<ResourceTopicDto> findBySchoolClassIdAndSubjectCode(long classId, String subjectCode);
	
	@Query("SELECT r.id AS id, r.title AS title, r.topic AS topic, r.postedDate AS postedDate FROM Resource r WHERE r.topic.id = :topicId")
	List<ResourceTopicDto> findDtoByTopicId(long topicId);
	
	@Query("SELECT r.fileUrls FROM Resource r WHERE r.id = :id")
	List<String> findFileUrlsById(long id);
}
