package com.chetraseng.springdatajpa.services.impl;

import com.chetraseng.springdatajpa.dto.NewStudentRequestDto;
import com.chetraseng.springdatajpa.dto.Pagination;
import com.chetraseng.springdatajpa.dto.StudentDto;
import com.chetraseng.springdatajpa.dto.StudentListDto;
import com.chetraseng.springdatajpa.exceptions.ResourceNotFoundException;
import com.chetraseng.springdatajpa.mappers.StudentMapper;
import com.chetraseng.springdatajpa.models.DepartmentModel;
import com.chetraseng.springdatajpa.models.StudentModel;
import com.chetraseng.springdatajpa.repository.StudentRepository;
import com.chetraseng.springdatajpa.services.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    @Override
    public List<StudentListDto> getAllStudents(Pagination pagination) {
        Pageable pageable = PageRequest.of(pagination.getPage(), pagination.getSize(), Sort.by("id").descending());
        /**
         * Similar to javascript
         * studentRepository.findAll().map(s => studentMapper.toStudentListDto(s))
         */
//        return studentRepository.findAll().
//                stream()
//                .map(student -> studentMapper.toStudentListDto(student)).toList();

        Page<StudentModel> studentPage = studentRepository.findAll(pageable);
        List<StudentModel> students = studentPage.getContent();

        // Update pagination
        pagination.setTotal(studentPage.getTotalElements());
        pagination.setTotalPage(studentPage.getTotalPages());

        List<StudentListDto> dtos = new ArrayList<>();
        for (StudentModel model : students) {
            StudentListDto dto = studentMapper.toStudentListDto(model);
            dtos.add(dto);
        }

        return dtos;
    }

    @Override
    public StudentDto findStudent(Long id) {
        Optional<StudentModel> student = studentRepository.findById(id);

        if (student.isEmpty()) {
            throw new ResourceNotFoundException("Student not not found");
        }
//        DepartmentModel department = student.get().getDepartment();
        return studentMapper.toStudentDto(student.get());

    }

    @Override
    public void addStudent(NewStudentRequestDto request) {
        StudentModel model = studentMapper.toStudentModel(request);
        studentRepository.save(model);
    }
}
