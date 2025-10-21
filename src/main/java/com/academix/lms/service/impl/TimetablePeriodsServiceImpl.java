package com.academix.lms.service.impl;

import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.academix.lms.exception.ResourceNotFoundException;
import com.academix.lms.exception.TeacherPeriodOverlappedException;
import com.academix.lms.model.dto.admin.input.AddPeriodDto;
import com.academix.lms.model.dto.admin.input.UpdateTimetableForm;
import com.academix.lms.model.dto.admin.output.TeacherDtoTimetable;
import com.academix.lms.model.dto.admin.output.TimetablePeriodDto;
import com.academix.lms.model.dto.admin.output.TimetableSubjectDto;
import com.academix.lms.model.entity.Subject;
import com.academix.lms.model.entity.Teacher;
import com.academix.lms.model.entity.Timetable;
import com.academix.lms.model.entity.TimetablePeriod;
import com.academix.lms.model.repo.SchoolClassRepository;
import com.academix.lms.model.repo.TeacherRepoistory;
import com.academix.lms.model.repo.TimetablePeriodRepository;
import com.academix.lms.model.repo.TimetableRepository;
import com.academix.lms.service.SubjectService;
import com.academix.lms.service.TimetablePeriodService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TimetablePeriodsServiceImpl implements TimetablePeriodService {

	private final SchoolClassRepository schoolClassRepo;
	private final TimetablePeriodRepository periodRepo;
	private final TimetableRepository timetableRepo;
	private final SubjectService subjectService;
	private final TeacherRepoistory teacherRepo;

	@Override
	public Map<String, Map<String, TimetablePeriodDto>> findPeriodsForTimetable(long id) {
		var periodList = periodRepo.findPeriodsByTimetableId(id);
		var periods = periodList.stream().collect(Collectors.groupingBy(period -> period.getDayOfWeek().name(),
				Collectors.toMap(period -> period.getStartTime().toString(), period -> mapToDto(period))));
		return periods;
	}

	@Override
	@Transactional
	public void updatePeriods(UpdateTimetableForm form) {
		var timetable = timetableRepo.findById(form.getId())
				.orElseThrow(() -> new ResourceNotFoundException("Timetable does not exists."));

		var periods = form.getPeriods().stream().map(dto -> {
			var subject = subjectService.findBySubjectCode(dto.getSubjectCode());
			var teacher = teacherRepo.findById(dto.getTeacherId())
					.orElseThrow(() -> new ResourceNotFoundException("Teacher does not exits."));
			return mapFromAddPeriodDtoToEntity(dto, timetable, subject, teacher);
		}).toList();
		
		periodRepo.deleteByTimetableId(form.getId());
		periodRepo.flush();
		try {
			periodRepo.saveAll(periods);
		} catch (Exception e) {
			throw new TeacherPeriodOverlappedException("Teacher already have an existing period at this day and time.");
		}
	}

	private TimetablePeriodDto mapToDto(TimetablePeriod period) {
		var subjectDto = new TimetableSubjectDto(period.getSubject().getCode(), period.getSubject().getName());
		
		var teacherDto = new TeacherDtoTimetable(period.getTeacher().getId(), period.getTeacher().getName());
		
		return new TimetablePeriodDto(subjectDto, teacherDto, null, period.getStartTime().toString(),
				period.getEndTime().toString(), period.getDayOfWeek().name());
	}
	
	private TimetablePeriodDto maptToDtoTeacherTimetable(TimetablePeriod period) {
		var subjectDto = new TimetableSubjectDto(period.getSubject().getCode(), period.getSubject().getName());
		var classInfo = schoolClassRepo.findClassInfoById(period.getTimetable().getId());
		return new TimetablePeriodDto(subjectDto, null, classInfo, period.getStartTime().toString(),
				period.getEndTime().toString(), period.getDayOfWeek().name());
	}

	private TimetablePeriod mapFromAddPeriodDtoToEntity(AddPeriodDto dto, Timetable timetable, Subject subject,
			Teacher teacher) {
		return TimetablePeriod.builder().timetable(timetable).subject(subject).teacher(teacher)
				.startTime(dto.getStartTime()).endTime(dto.getEndTime()).dayOfWeek(dto.getDayOfWeek()).build();
	}

	@Override
	public Map<String, Map<String, TimetablePeriodDto>> findPeriodsForTeacher(long teacherId) {
		var periodList = periodRepo.findPeriodsByTeacherId(teacherId);

	    var periods = periodList.stream()
	        .collect(Collectors.groupingBy(
	            period -> period.getDayOfWeek().name(),
	            Collectors.toMap(
	                period -> period.getStartTime().toString(),
	                period -> maptToDtoTeacherTimetable(period)
	            )
	        ));

	    return periods;
	}

	@Override
	public Map<String, Map<String, TimetablePeriodDto>> findPeriodsForStudent(long enrollmentId) {
		var periodsList = periodRepo.getStudentTimetablePeriods(enrollmentId);
		var periods = periodsList.stream()
				.collect(Collectors.groupingBy(
						period -> period.getDayOfWeek().name(),
						Collectors.toMap(
								period -> period.getStartTime().toString(),
								period -> mapToDto(period)
								)
						));
				
		return periods;
	}
}
