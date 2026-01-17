package com.chetraseng.springdatajpa.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentDto extends StudentListDto {
    @JsonProperty("email_address")
    private String email;
}
