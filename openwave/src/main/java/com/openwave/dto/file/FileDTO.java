package com.openwave.dto.file;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class FileDTO {
    private Long fileId;
    private String originalName;
    private String savedName;
    private String mimeType;
    private Long size;
    private LocalDateTime uploadedAt;
}
