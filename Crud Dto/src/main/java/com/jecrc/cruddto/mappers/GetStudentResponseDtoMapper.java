package com.jecrc.cruddto.mappers;

import com.jecrc.cruddto.dto.GetStudentResponseDto;
import com.jecrc.cruddto.entity.Student;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface GetStudentResponseDtoMapper {
    GetStudentResponseDto toResponse(Student entity);
    List<GetStudentResponseDto> toResponseList(List<Student> entities);
}
