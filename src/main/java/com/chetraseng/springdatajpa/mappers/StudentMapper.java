package com.chetraseng.springdatajpa.mappers;

import com.chetraseng.springdatajpa.dto.NewStudentRequestDto;
import com.chetraseng.springdatajpa.dto.StudentDto;
import com.chetraseng.springdatajpa.dto.StudentListDto;
import com.chetraseng.springdatajpa.models.StudentModel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface StudentMapper {
    StudentListDto toStudentListDto(StudentModel model);
    StudentDto toStudentDto(StudentModel model);

    @Mapping(target = "id", ignore = true)
    StudentModel toStudentModel(NewStudentRequestDto dto);
}
