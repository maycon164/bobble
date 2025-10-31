package com.bimple.demo.services;

import com.bimple.demo.infra.repository.PostRepositoryInterface;

public class PostService {

    private final PostRepositoryInterface postRepository;

    public PostService(PostRepositoryInterface postRepositor) {
        this.postRepository = postRepositor;
    }



}
