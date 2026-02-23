package com.my.fileservice.controller;

import com.my.fileservice.dto.FileUploadRequest;
import com.my.fileservice.dto.FileUploadResponse;
import com.my.fileservice.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/files")
@RequiredArgsConstructor
public class FileController {

    private final FileService fileService;

    @PostMapping(value = "/upload",
    consumes = {MediaType.MULTIPART_FORM_DATA_VALUE},
    produces = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<FileUploadResponse> uploadFile(@Validated @RequestParam("file") MultipartFile file,
                                     @RequestParam("name") String name) {
        return ResponseEntity.ok(
                fileService.upload(FileUploadRequest.builder()
                        .fileName(name)
                        .file(file)
                        .build())
                );
    }

}
