package com.academix.lms.utils;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import com.academix.lms.consts.enums.UploadType;
import com.academix.lms.service.FileStorageService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class FileUtils {

	private final FileStorageService fileStorageService;
	
	public List<String> processFileUrls(List<MultipartFile> files, UploadType type) {
		List<String> fileUrls = new ArrayList<>();
		if(files != null) {
			for(var file : files) {
				var url = fileStorageService.saveFile(file, type);
				fileUrls.add(url);
			}
		}
		return fileUrls;
	}
	
	public void deleteFile(Path filePath) throws IOException {
		fileStorageService.deleteFile(filePath);
	}
	
}
