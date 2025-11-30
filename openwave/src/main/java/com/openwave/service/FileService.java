package com.openwave.service;

import org.springframework.web.multipart.MultipartFile;

import com.openwave.dto.file.FileDTO;

public interface FileService {

	public FileDTO getFile(Long fileId);
	
	public byte[] loadFile(Long fileId);
	
	public String getFileUrl(Long fileId);
	
    Long saveFile(MultipartFile file) throws Exception;
	
}
