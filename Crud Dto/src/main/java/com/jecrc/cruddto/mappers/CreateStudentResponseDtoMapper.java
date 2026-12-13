package com.jecrc.cruddto.mappers;

import com.jecrc.cruddto.dto.CreateStudentRequestDto;
import com.jecrc.cruddto.dto.CreateStudentResponseDto;
import com.jecrc.cruddto.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CreateStudentResponseDtoMapper {
    CreateStudentResponseDto toResponse(Student entity);

    @Mapping(target = "id", ignore = true)
    Student toEntity(CreateStudentRequestDto studentRequestDto); 
}
