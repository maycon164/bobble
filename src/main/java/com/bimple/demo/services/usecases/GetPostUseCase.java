package com.bimple.demo.services.usecases;


import com.bimple.demo.domain.Post;
import com.bimple.demo.domain.User;
import com.bimple.demo.exceptions.NotFound;
import com.bimple.demo.infra.repository.PostRepositoryInterface;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.Assert;

import java.util.UUID;

@Slf4j
public class GetPostUseCase {

    private final PostRepositoryInterface postRepository;

    public GetPostUseCase(PostRepositoryInterface postRepository) {
        this.postRepository = postRepository;
    }

    public Post execute(User user, UUID postId) {
        Post post = this.postRepository.findById(postId).orElseThrow(() -> new NotFound("Post with id %s not found".formatted(postId)));
        post.validateBelongsTo(user);
        return post;
    }
}
