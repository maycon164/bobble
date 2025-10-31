package com.bimple.demo.dto;

import org.springframework.util.Assert;

public record GetPostDTO(
        Integer pageNumber,
        Integer pageSize
) {

    private static final int DEFAULT_PAGE_NUMBER = 1;
    private static final int DEFAULT_PAGE_SIZE = 10;

    public GetPostDTO {
        if(pageNumber == null) pageNumber = DEFAULT_PAGE_NUMBER;
        if(pageSize == null) pageSize = DEFAULT_PAGE_SIZE;

        Assert.isTrue(pageNumber > 0, "pageNumber must be greater than 0");
        Assert.isTrue(pageSize > 0, "pageSize must be greater than 0");

    }

}
