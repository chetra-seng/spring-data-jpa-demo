package com.chetraseng.springdatajpa.controllers;

import com.chetraseng.springdatajpa.dto.*;
import com.chetraseng.springdatajpa.models.StudentModel;
import com.chetraseng.springdatajpa.services.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(StudentController.BASE_URL)
public class StudentController {
    public static final String BASE_URL = "/api/v1/students";

    private final StudentService studentService;

    @GetMapping
    public ResponseEntity<PaginationResponse<StudentListDto>> getStudents(Pagination pagination){
        PaginationResponse<StudentListDto> response = new PaginationResponse<>();
        response.setData(studentService.getAllStudents(pagination));
        response.setPagination(pagination);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudent(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.findStudent(id));
    }

    @PostMapping
    public ResponseEntity<Void> addStudent(@RequestBody NewStudentRequestDto request) {
        studentService.addStudent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }
}
