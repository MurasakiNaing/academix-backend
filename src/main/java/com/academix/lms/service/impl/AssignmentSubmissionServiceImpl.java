package com.academix.lms.service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.academix.lms.exception.ResourceNotFoundException;
import com.academix.lms.model.dto.student.input.AssignmentSubmissionForm;
import com.academix.lms.model.dto.student.output.AssignmentSubmissionAttachmentsDto;
import com.academix.lms.model.dto.student.output.SubmissionDetailsDto;
import com.academix.lms.model.dto.teacher.input.GradeAssignmentForm;
import com.academix.lms.model.dto.teacher.output.StudentAssignmentSubmissionDto;
import com.academix.lms.model.entity.AssignmentSubmission;
import com.academix.lms.model.repo.AssignmentRepository;
import com.academix.lms.model.repo.AssignmentSubmissionRepository;
import com.academix.lms.model.repo.EnrollmentRepository;
import com.academix.lms.service.AssignmentSubmissionService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AssignmentSubmissionServiceImpl extends MaterialUtils implements AssignmentSubmissionService {

	private final AssignmentSubmissionRepository submissionRepo;
	private final EnrollmentRepository enrollmentRepo;
	private final AssignmentRepository assignmentRepo;

	@Override
	@Transactional
	public void saveSubmission(AssignmentSubmissionForm form, List<MultipartFile> files) {
		var submission = new AssignmentSubmission();
		List<String> fileUrls = new ArrayList<String>();

		if (form.getId() != null) {
			submission.setId(form.getId());
			var existingFiles = submissionRepo.findFileUrlsById(form.getId());
			fileUrls = updateFiles(existingFiles, files, form.getUploadType(), fileUrls);
		} else {
			fileUrls = fileUtils.processFileUrls(files, form.getUploadType());
		}

		var enrollment = enrollmentRepo.findById(form.getEnrollmentId())
				.orElseThrow(() -> new ResourceNotFoundException("Enrollment does not exists."));
		var assignment = assignmentRepo.findById(form.getAssignmentId())
				.orElseThrow(() -> new ResourceNotFoundException("Assignment does not exists."));

		submission.setFileUrls(fileUrls);
		submission.setLinkUrls(form.getUrlLinks());
		submission.setEnrollment(enrollment);
		submission.setAssignment(assignment);
		submission.setSubmittedTime(LocalDateTime.now());

		submissionRepo.save(submission);
	}

	@Override
	public AssignmentSubmissionAttachmentsDto getSubmittedAttachments(long assignmentId, long enrollmentId) {
		var submission = submissionRepo.getSubmissionAttachments(assignmentId, enrollmentId);
		if (submission != null) {
			return new AssignmentSubmissionAttachmentsDto(submission.getId(), submission.getFileUrls(),
					submission.getLinkUrls());
		}
		return null;
	}

	@Override
	public List<StudentAssignmentSubmissionDto> getStudentsSubmissions(long materialId, long classId) {
		return submissionRepo.getSubmissionsForAssignment(materialId, classId);
	}

	@Override
	@Transactional
	public void gradeAssignment(GradeAssignmentForm form) {
		if(form.getSubmissionId() == null) {
			// Student did not submit so there will be no entity, thus save it while grading.
			var enrollment = enrollmentRepo.findById(form.getEnrollmentId())
					.orElseThrow(() -> new ResourceNotFoundException("Enrollment does not exists."));
			var assignment = assignmentRepo.findById(form.getAssignmentId())
					.orElseThrow(() -> new ResourceNotFoundException("Assignment does not exists."));
			var submission = new AssignmentSubmission();
			submission.setAssignment(assignment);
			submission.setEnrollment(enrollment);
			submission.setScore(form.getScore());
			submission.setFeedback(form.getFeedback());
			
			submissionRepo.save(submission);
		} else {
			submissionRepo.gradeAssignment(form.getScore(), form.getFeedback(), form.getSubmissionId(), LocalDateTime.now());
		}
	}

	@Override
	public SubmissionDetailsDto getSubmissionDetails(long assignmentId, long enrollmentId) {
		var submission = submissionRepo.findByAssignmentIdAndEnrollmentId(assignmentId, enrollmentId);
		var assignment = submission.getAssignment();
		return new SubmissionDetailsDto(assignment.getTitle(), submission.getEnrollment().getStudent().getName(),assignment.getPoints(), submission.getScore(), submission.getFeedback(), assignment.getDeadline(), submission.getSubmittedTime(), submission.getGradedTime(), submission.getFileUrls(), submission.getLinkUrls());
	}

}
