package com.academix.lms.service.impl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.academix.lms.consts.enums.UploadType;
import com.academix.lms.service.FileStorageService;

@Service
public class FileStorageServiceImpl implements FileStorageService {

	private final Path uploadDir = Paths.get("uploads/resource");
	private final Path assignmentUploadDir = Paths.get("uploads/assignment");
	private final Path submissionUploadDir = Paths.get("uploads/submission");
	
	@Override
	public String saveFile(MultipartFile file, UploadType type) {
		try {
			String fileName = StringUtils.cleanPath(file.getOriginalFilename());
			String extension = fileName.substring(fileName.lastIndexOf("."));
			String baseName = fileName.substring(0, fileName.lastIndexOf("."));
			
			// Generate UUID for file
			String uniqueFileName = baseName + "_" + UUID.randomUUID() + extension;
			Path target = null;
			String baseUrl;
			if(type == UploadType.NormalUpload) {
				target = uploadDir.resolve(uniqueFileName);
				baseUrl = "uploads/resource/";
			} else if(type == UploadType.Assignment) {
				target = assignmentUploadDir.resolve(uniqueFileName);
				baseUrl = "uploads/assignment/";
			} else if(type == UploadType.Submission) {
				target = submissionUploadDir.resolve(uniqueFileName);
				baseUrl = "uploads/submission/";
			} else {
				throw new RuntimeException();
			}
			Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
			return baseUrl + uniqueFileName;
		} catch (IOException e) {
			e.printStackTrace();
			throw new RuntimeException();
		}
	}

	@Override
	public void deleteFile(Path filePath) throws IOException {
		if(Files.exists(filePath)) {
			Files.delete(filePath);
		}
	}

}
