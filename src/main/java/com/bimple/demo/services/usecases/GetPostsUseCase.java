package com.bimple.demo.services.usecases;

import com.bimple.demo.domain.Post;
import com.bimple.demo.domain.User;
import com.bimple.demo.dto.GetPostDTO;
import com.bimple.demo.dto.PaginatedResult;
import com.bimple.demo.infra.repository.PostRepositoryInterface;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

@Slf4j
public class GetPostsUseCase {

    private final PostRepositoryInterface postRepository;

    public GetPostsUseCase(PostRepositoryInterface postRepository) {
        this.postRepository = postRepository;
    }

    public PaginatedResult<Post> execute(User user, GetPostDTO getPostDTO) {
        log.info("Buscando os posts do usuário com email {}, paginação pageNumber {} e pageSize {}", user.getEmail(), getPostDTO.pageNumber(), getPostDTO.pageSize());
        Page<Post> result =  this.postRepository.findAll(PageRequest.of(getPostDTO.pageNumber(), getPostDTO.pageSize()));
        return new PaginatedResult<>(result.getContent(), result.getTotalPages());
    }

}
