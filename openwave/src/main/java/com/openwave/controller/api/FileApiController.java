package com.openwave.controller.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.openwave.dto.file.FileDTO;
import com.openwave.service.FileService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/files")
public class FileApiController {

    private final FileService fileService;

    @GetMapping("/{fileId}")
    public ResponseEntity<byte[]> getFile(@PathVariable Long fileId) {
        FileDTO file = fileService.getFile(fileId);
        if (file == null) {
            return ResponseEntity.notFound().build();
        }

        byte[] data = fileService.loadFile(fileId);
        if (data == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .header("Content-Type", file.getMimeType())
                .body(data);
    }
}
