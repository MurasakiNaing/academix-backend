package com.academix.lms.service;

import java.io.IOException;
import java.nio.file.Path;

import org.springframework.web.multipart.MultipartFile;

import com.academix.lms.consts.enums.UploadType;

public interface FileStorageService {

	String saveFile(MultipartFile file, UploadType type);
	
	void deleteFile(Path filePath) throws IOException;
	
}
