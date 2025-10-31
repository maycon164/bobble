package com.bimple.demo.dto;

import java.util.List;

public record PaginatedResult<T>(
        List<T> items,
        Integer pageSize
) { }
