package com.openwave.service;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.openwave.dto.file.FileDTO;
import com.openwave.mapper.FileMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LocalStorageServiceImpl implements FileStorageService {

    private final FileMapper fileMapper; // file 테이블 INSERT 용
	
    @Value("${file.upload.dir}")
    private String uploadDir;

    @Override
    public void save(String savedName, MultipartFile file) throws Exception {
        Path dest = Paths.get(uploadDir, savedName);
        Files.createDirectories(dest.getParent());
        file.transferTo(dest.toFile());
    }

    @Override
    public byte[] load(String savedName) {
        try {
            String fullPath = uploadDir + savedName;
            File file = new File(fullPath);

            if (!file.exists()) {
                return null;
            }
            return Files.readAllBytes(file.toPath());

        } catch (Exception e) {
            throw new RuntimeException("파일 조회 실패: " + savedName, e);
        }
    }

    @Override
    public String generateUrl(String savedName) {
        return "/files/" + savedName;
    }
    

    @Override
    public Long store(MultipartFile file) {

        try {
            // 1) 저장 파일명 생성
            String original = file.getOriginalFilename();
            String saved = System.currentTimeMillis() + "_" + original;

            // 2) 로컬 저장
            Path dest = Paths.get(uploadDir, saved);
            Files.createDirectories(dest.getParent());
            file.transferTo(dest.toFile());

            // 3) DB 저장
            FileDTO dto = new FileDTO();
            dto.setOriginalName(original);
            dto.setSavedName(saved);
            dto.setMimeType(file.getContentType());
            dto.setSize(file.getSize());

            fileMapper.insertFile(dto);

            return dto.getFileId(); // PK 반환

        } catch (Exception e) {
            throw new RuntimeException("파일 저장 실패", e);
        }
    }
}

