package com.chetraseng.springdatajpa.seeds;

import com.chetraseng.springdatajpa.models.DepartmentModel;
import com.chetraseng.springdatajpa.models.StudentModel;
import com.chetraseng.springdatajpa.repository.DepartmentRepository;
import com.chetraseng.springdatajpa.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@Profile("dev")
@RequiredArgsConstructor
public class StudentAndDepSeed implements CommandLineRunner {
    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;

    @Override
    public void run(String... args) throws Exception {
        DepartmentModel department =  DepartmentModel
                .builder().depName("IT").build();

        department = departmentRepository.save(department);

        StudentModel john = StudentModel
                .builder()
                .email("john@gmail.com")
                .firstName("John")
                .lastName("He")
                .department(department)
                .build();
        StudentModel hehe = StudentModel
                .builder()
                .email("hehe@gmail.com")
                .firstName("He")
                .lastName("He")
                .department(department)
                .build();

        StudentModel jane = new StudentModel();
        jane.setEmail("jane@gmail.com");
        jane.setFirstName("Jane");
        jane.setLastName("Ny");
        jane.setDepartment(department);

//        List<StudentModel> students = new ArrayList<>();
//        students.add(john);
//        students.add(jane);
//        students.add(hehe);

        studentRepository.saveAll(List.of(jane, john, hehe));
    }
}
