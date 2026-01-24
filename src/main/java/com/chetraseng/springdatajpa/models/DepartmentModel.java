package com.chetraseng.springdatajpa.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "departments")
@Entity
@Builder
public class DepartmentModel extends IdBasedModel {
    @Column(name = "dep_name", columnDefinition = "varchar(100)")
    private String depName;

//    @OneToMany(mappedBy = "department")
//    private List<StudentModel> students;
}
