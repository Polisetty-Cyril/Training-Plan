package com.example.customerapi.dto;

import java.util.List;

public record PageResponse<T> (
        List<T> content, int pages, int size, long totalElements, int totalPages
) {}
