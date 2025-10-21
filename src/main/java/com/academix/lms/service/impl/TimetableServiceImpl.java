package com.academix.lms.service.impl;

import java.time.LocalTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.academix.lms.exception.ResourceNotFoundException;
import com.academix.lms.model.dto.admin.input.CreateTimetableForm;
import com.academix.lms.model.repo.SchoolClassRepository;
import com.academix.lms.model.repo.TimetableRepository;
import com.academix.lms.model.shared.dto.TimetableDto;
import com.academix.lms.service.TimetablePeriodService;
import com.academix.lms.service.TimetableService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TimetableServiceImpl implements TimetableService {

	private final TimetableRepository timetableRepo;
	private final TimetablePeriodService periodService;
	private final SchoolClassRepository schoolClassRepo;

	@Override
	public TimetableDto getTimetable(long id) {
		var timetable = timetableRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Timetable does not exists."));
		var periods = periodService.findPeriodsForTimetable(id);
		return new TimetableDto(timetable.getId(), timetable.getName(), timetable.getStartTime(),
				timetable.getEndTime(), timetable.getBreakTimeStart(), timetable.getBreakTimeEnd(), periods);
	}

	@Override
	@Transactional
	public void createTimetable(CreateTimetableForm form) {
		var timetable = timetableRepo.findById(form.getId())
				.orElseThrow(() -> new ResourceNotFoundException("Timetable does not exists."));
		timetable.setStartTime(form.getStartTime());
		timetable.setEndTime(form.getEndTime());
		timetable.setBreakTimeStart(form.getBreakTimeStart());
		timetable.setBreakTimeEnd(form.getBreakTimeEnd());
		timetableRepo.save(timetable);
	}

	@Override
	public TimetableDto getTeacherTimetable(long teacherId) {
		var periods = periodService.findPeriodsForTeacher(teacherId);
		var timetable = new TimetableDto(null, "Teacher", LocalTime.of(9, 00), LocalTime.of(17, 00), null, null,
				periods);
		return timetable;
	}

	@Override
	public TimetableDto getStudentTimetable(long enrollmentId) {
		var periods = periodService.findPeriodsForStudent(enrollmentId);
		var sc = schoolClassRepo.findByEnrollmentId(enrollmentId);
		var timetable = new TimetableDto(null, sc.getName(), sc.getTimetable().getStartTime(),
				sc.getTimetable().getEndTime(), sc.getTimetable().getBreakTimeStart(), sc.getTimetable().getBreakTimeEnd(), periods);
		return timetable;
	}

}
