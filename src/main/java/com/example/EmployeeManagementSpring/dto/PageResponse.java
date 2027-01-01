//This page response purpose is to:
// + Avoid expose db structure
// + Ensure that the db give the API what it required
// + Avoid trouble when adding relationship in the future

package com.example.EmployeeManagementSpring.dto;

import org.springframework.data.domain.Page;

import java.util.List;

public record PageResponse <T>(
        List<T> content,
        int page,
        int size,
        long totalElements,
        int totalPages
) {
    public static <T> PageResponse<T> of(Page<T> page){
        return new PageResponse<>(
                page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getNumberOfElements(),
                page.getTotalPages()
        );
    }
}
