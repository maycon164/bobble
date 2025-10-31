package com.bimple.demo.infra.repository;

import com.bimple.demo.domain.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PostRepositoryInterface extends JpaRepository<Post, UUID> {

}
