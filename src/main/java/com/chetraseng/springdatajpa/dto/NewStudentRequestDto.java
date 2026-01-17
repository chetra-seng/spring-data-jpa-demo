package com.chetraseng.springdatajpa.dto;

import lombok.Data;

@Data
public class NewStudentRequestDto {
    private String firstName;
    private String lastName;
    private String email;
}
