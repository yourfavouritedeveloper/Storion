package com.my.fileservice.mapper;

import com.my.fileservice.dao.entity.FileEntity;
import com.my.fileservice.dto.FileUploadRequest;
import com.my.fileservice.dto.FileUploadResponse;
import org.mapstruct.Mapper;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@Mapper(componentModel = "spring")
public interface FileMapper {


    default FileEntity toFileEntity(FileUploadRequest fileUploadRequest) {
        return FileEntity.builder()
                .fileName(fileUploadRequest.getFileName())
                .size(fileUploadRequest.getFile().getSize())
                .build();
    }

    FileUploadResponse toFileUploadResponse(FileEntity fileEntity);
}
