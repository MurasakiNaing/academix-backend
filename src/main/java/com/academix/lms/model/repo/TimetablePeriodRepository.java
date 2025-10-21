package com.academix.lms.model.repo;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.academix.lms.model.dto.student.output.ClassScheduleDto;
import com.academix.lms.model.dto.student.output.SubjectTeacherProjection;
import com.academix.lms.model.dto.teacher.output.TeacherClassListDto;
import com.academix.lms.model.entity.TimetablePeriod;
import com.academix.lms.model.shared.dto.UpcomingPeriodDto;
import com.academix.lms.model.shared.dto.UserClassesDto;

public interface TimetablePeriodRepository extends JpaRepository<TimetablePeriod, Long> {

	List<TimetablePeriod> findPeriodsByTimetableId(long id);
	
	@Query("""
			SELECT p FROM TimetablePeriod p
			WHERE p.teacher.id = :teacherId AND p.timetable.schoolClass.isCurrent = true
			""")
	List<TimetablePeriod> findPeriodsByTeacherId(long teacherId);
	
	void deleteByTimetableId(long id);
	
	@Query("""
		    SELECT DISTINCT new com.academix.lms.model.shared.dto.UserClassesDto(
		    	tp.timetable.id,
		    	tp.timetable.schoolClass.academicYear.name,
		    	tp.timetable.schoolClass.name,
		    	tp.subject.code,
		    	tp.subject.name,
		    	tp.subject.curriculum.name
		    )
		    FROM TimetablePeriod tp
		    WHERE tp.teacher.id = :teacherId
		    AND tp.timetable.schoolClass.isCurrent = true
		    """)
	List<UserClassesDto> findClassesByTeacherId(long teacherId);
	
	@Query("""
		    SELECT new com.academix.lms.model.dto.teacher.output.TeacherClassListDto(
		        tp.timetable.id,
		        tp.timetable.schoolClass.academicYear.name,
		        tp.timetable.schoolClass.name,
		        tp.subject.code,
		        tp.subject.name,
		        tp.subject.curriculum.name,
		        COUNT(DISTINCT e.id)
		    )
		    FROM TimetablePeriod tp
		    JOIN Enrollment e ON e.schoolClass.id = tp.timetable.schoolClass.id
		    JOIN e.subjects es
		    JOIN es.subject sub
		    WHERE tp.teacher.id = :teacherId
		      AND tp.timetable.schoolClass.isCurrent = :isCurrent
		      AND sub.code = tp.subject.code
		    GROUP BY tp.timetable.id,
		             tp.timetable.schoolClass.academicYear.name,
		             tp.timetable.schoolClass.name,
		             tp.subject.code,
		             tp.subject.name,
		             tp.subject.curriculum.name
		""")
		List<TeacherClassListDto> findTeacherClassList(long teacherId, boolean isCurrent);
	
	@Query("""
			SELECT new com.academix.lms.model.shared.dto.UpcomingPeriodDto(
				tp.timetable.schoolClass.name,
				tp.timetable.schoolClass.academicYear.name,
				tp.subject.name,
				tp.subject.curriculum.name,
				tp.startTime,
				tp.endTime
			) FROM TimetablePeriod tp
			WHERE tp.teacher.id = :teacherId
			AND (tp.dayOfWeek = :day AND tp.startTime >= :time)
			AND tp.timetable.schoolClass.isCurrent = true
			""")
	List<UpcomingPeriodDto> findUpcomingPeriodsOfTeacher(long teacherId, DayOfWeek day, LocalTime time);
	
	@Query("""
			SELECT new com.academix.lms.model.shared.dto.UpcomingPeriodDto(
				tp.timetable.schoolClass.name,
				tp.timetable.schoolClass.academicYear.name,
				tp.subject.name,
				tp.subject.curriculum.name,
				tp.startTime,
				tp.endTime
			) FROM TimetablePeriod tp
			JOIN Enrollment e on e.schoolClass.id = tp.timetable.id
			WHERE e.student.email = :email
			AND (tp.dayOfWeek = :day AND tp.startTime >= :time)
			AND tp.timetable.schoolClass.isCurrent = true
			""")
	List<UpcomingPeriodDto> findUpcomingPeriodOfStudent(String email, DayOfWeek day, LocalTime time);
	
	@Query("SELECT tp.dayOfWeek FROM TimetablePeriod tp WHERE tp.timetable.id = :timetableId AND tp.teacher.id = :teacherId AND tp.subject.code = :subjectCode")
	List<DayOfWeek> getDayofWeekByTimetableIdAndTeacherIdAndSubjectCode(long timetableId, long teacherId, String subjectCode);
	
	
	@Query("""
			SELECT CASE WHEN COUNT(tp) > 0 THEN true ELSE false END
			FROM TimetablePeriod tp
			WHERE tp.teacher.id = :teacherId
			AND tp.subject.code = :subjectCode
			AND tp.timetable.schoolClass.id = :classId
			""")
	boolean isAuthorizedFor(long teacherId, long classId, String subjectCode);
	
	@Query("""
			SELECT new com.academix.lms.model.dto.student.output.ClassScheduleDto(tp.dayOfWeek, tp.startTime, tp.endTime) FROM TimetablePeriod tp
			WHERE tp.timetable.id = :classId
			AND tp.subject.code = :subjectCode
			""")
	List<ClassScheduleDto> getScheduleForClass(String subjectCode, long classId);
	
	SubjectTeacherProjection findDistinctBySubjectCodeAndTimetableId(String subjectCode, Long timetableId);
	
	@Query("""
			SELECT tp FROM TimetablePeriod tp
			JOIN tp.subject s
			JOIN Enrollment e on tp.timetable.id = e.schoolClass.id
			JOIN e.subjects es
			WHERE s.code = es.subject.code
			AND es.active = true
			AND e.id = :enrollmentId
			""")
	List<TimetablePeriod> getStudentTimetablePeriods(long enrollmentId);
	
	boolean existsBySubjectCode(String code);
}
