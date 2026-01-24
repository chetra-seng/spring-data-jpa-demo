package com.chetraseng.springdatajpa.dto;

import lombok.Data;

import java.util.List;

@Data
public class PaginationResponse<T> {
    private List<T> data;
    private Pagination pagination;
}
