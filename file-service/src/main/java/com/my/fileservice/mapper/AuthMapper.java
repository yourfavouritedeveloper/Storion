package com.my.fileservice.mapper;

import com.my.fileservice.dao.entity.AuthEntity;
import com.my.fileservice.dto.AuthRequestDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AuthMapper {

    AuthEntity toAuthEntity(AuthRequestDto authRequestDto);

    AuthRequestDto toAuthRequestDto(AuthEntity authEntity);

}
