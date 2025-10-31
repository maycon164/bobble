package com.bimple.demo.services.usecases;


import com.bimple.demo.domain.Post;
import com.bimple.demo.domain.User;
import com.bimple.demo.dto.CreatePostDTO;
import com.bimple.demo.infra.repository.PostRepositoryInterface;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class CreatePostUseCase {

    private final PostRepositoryInterface postRepository;

    public CreatePostUseCase(PostRepositoryInterface postRepository) {
        this.postRepository = postRepository;
    }

    public Post execute(User user, CreatePostDTO createPostDTO) {
        Post post = user.createPost(createPostDTO.contents());
        log.info("Usuário criou um novo post as {}", post.getCreatedDate());
        return this.postRepository.save(post);
    }
}
