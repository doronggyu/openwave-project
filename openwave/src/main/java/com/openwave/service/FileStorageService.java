package com.openwave.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileStorageService {

    // 저장된 saved_name 기반으로 실제 파일 byte[] 반환
    byte[] load(String savedName);

    // 프론트에서 사용 가능한 URL 생성
    String generateUrl(String savedName);
    
    void save(String savedName, MultipartFile file) throws Exception;
    
    Long store(MultipartFile file);


}
