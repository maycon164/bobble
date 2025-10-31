package com.bimple.demo.services.usecases;

import com.bimple.demo.domain.Post;
import com.bimple.demo.domain.User;
import com.bimple.demo.exceptions.NotFound;
import com.bimple.demo.infra.repository.PostRepositoryInterface;

import java.util.UUID;

public class DeletePostUseCase {

    private final PostRepositoryInterface postRepository;

    public DeletePostUseCase(PostRepositoryInterface postRepository) {
        this.postRepository = postRepository;
    }

    public void execute(User user, UUID postId) {
        Post post = this.postRepository.findById(postId).orElseThrow(() -> new NotFound("Post with id %s not found".formatted(postId)));
        post.validateBelongsTo(user);
        this.postRepository.delete(post);
    }

}
