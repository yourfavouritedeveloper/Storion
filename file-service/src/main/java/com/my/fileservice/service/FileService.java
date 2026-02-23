package com.my.fileservice.service;

import com.my.fileservice.dao.entity.FileEntity;
import com.my.fileservice.dao.repository.FileRepository;
import com.my.fileservice.dto.FileUploadRequest;
import com.my.fileservice.dto.FileUploadResponse;
import com.my.fileservice.mapper.FileMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FileService {

    private final FileRepository fileRepository;
    private final FileMapper fileMapper;
    private final MinioStorageService minioStorageService;


    @Value("${minio.bucket}")
    private String bucketName;

    public FileUploadResponse upload(FileUploadRequest request) {

        try {

            String objectName = UUID.randomUUID() + "_" + request.getFile().getOriginalFilename();



            minioStorageService.upload(
                    objectName,
                    request.getFile().getInputStream(),
                    request.getFile().getSize(),
                    request.getFile().getContentType()
            );


            FileEntity fileEntity = fileMapper.toFileEntity(request);
            String fileUrl = minioStorageService.getFileUrl(objectName);
            fileEntity.setUrl(fileUrl);

            fileRepository.save(fileEntity);

            return fileMapper.toFileUploadResponse(fileEntity);

        } catch (Exception e) {
            throw new RuntimeException("File upload failed", e);
        }
    }



}
