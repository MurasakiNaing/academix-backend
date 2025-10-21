package com.academix.lms.model.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.academix.lms.model.dto.teacher.output.ExamBriefDto;
import com.academix.lms.model.entity.Exam;
import com.academix.lms.model.repo.custom.CustomExamRepo;
import com.academix.lms.model.shared.dto.ExamDetailsDto;
import com.academix.lms.model.shared.dto.ExamListDto;

public interface ExamRepository extends JpaRepository<Exam, Long>, CustomExamRepo {

	List<Exam> findByClasses_Id(long id);

	@Query("""
			SELECT new com.academix.lms.model.shared.dto.ExamListDto(e.id, e.name, s.code, s.name, g.name, e.date, e.startTime) FROM Exam e
			JOIN e.grade g
			JOIN e.subject s
			JOIN e.classes c
			WHERE c.id = :classId AND s.code = :subjectCode
			""")
	List<ExamListDto> findByClassAndSubject(long classId, String subjectCode);

	@Query("""
			SELECT new com.academix.lms.model.shared.dto.ExamDetailsDto(e.id, e.name, e.grade.name, e.subject.name, e.subject.code, e.date, e.startTime, e.duration) 
			FROM Exam e
			WHERE e.id = :examId
			AND e.subject.code = :subjectCode
			""")
	ExamDetailsDto getTeacherExamDetails(long examId, String subjectCode);
	
	@Query("""
			SELECT new com.academix.lms.model.dto.teacher.output.ExamBriefDto(e.id, e.name) FROM Exam e
			JOIN e.subject s
			JOIN e.classes c
			WHERE c.id = :classId AND s.code = :subjectCode
			""")
	List<ExamBriefDto> findExamBriefDtoByClassAndSubject(long classId, String subjectCode);
}
