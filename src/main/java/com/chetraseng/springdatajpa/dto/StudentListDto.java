package com.chetraseng.springdatajpa.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class StudentListDto {
    private Long id;
    private String firstName;
    private String lastName;
}
