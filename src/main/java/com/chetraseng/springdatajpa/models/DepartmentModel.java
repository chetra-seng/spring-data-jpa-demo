package com.chetraseng.springdatajpa.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "departments")
@Entity
public class DepartmentModel extends IdBasedModel {
    @Column(name = "dep_name", columnDefinition = "varchar(100)")
    private String depName;
}
