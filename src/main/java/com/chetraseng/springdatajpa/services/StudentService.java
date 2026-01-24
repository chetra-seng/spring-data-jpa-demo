package com.chetraseng.springdatajpa.services;

import com.chetraseng.springdatajpa.dto.NewStudentRequestDto;
import com.chetraseng.springdatajpa.dto.Pagination;
import com.chetraseng.springdatajpa.dto.StudentDto;
import com.chetraseng.springdatajpa.dto.StudentListDto;
import com.chetraseng.springdatajpa.models.StudentModel;

import java.util.List;

public interface StudentService {
    List<StudentListDto> getAllStudents(Pagination pagination);

    StudentDto findStudent(Long id);

    void addStudent(NewStudentRequestDto request);
}
