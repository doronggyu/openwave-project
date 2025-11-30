package com.openwave.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.openwave.dto.file.FileDTO;
import com.openwave.mapper.FileMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FileServiceImpl implements FileService {

    private final FileMapper fileMapper;
    private final FileStorageService storageService;

    public FileDTO getFile(Long fileId) {
        return fileMapper.findById(fileId);
    }

    public byte[] loadFile(Long fileId) {
        FileDTO file = fileMapper.findById(fileId);
        if (file == null) return null;

        return storageService.load(file.getSavedName());
    }

    public String getFileUrl(Long fileId) {
        FileDTO file = fileMapper.findById(fileId);
        if (file == null) return null;

        return storageService.generateUrl(file.getSavedName());
    }
    
    @Override
    public Long saveFile(MultipartFile multipartFile) throws Exception {

        if (multipartFile == null || multipartFile.isEmpty()) {
            return null;
        }

        String original = multipartFile.getOriginalFilename();
        String savedName = UUID.randomUUID().toString() + "_" + original;

        // 실제 디스크 저장
        storageService.save(savedName, multipartFile);

        // DB 저장
        FileDTO dto = new FileDTO();
        dto.setOriginalName(original);
        dto.setSavedName(savedName);
        dto.setMimeType(multipartFile.getContentType());
        dto.setSize(multipartFile.getSize());

        fileMapper.insertFile(dto);

        return dto.getFileId();
    }
}

