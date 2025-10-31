package com.bimple.demo.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.springframework.util.Assert;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
public class Post {

    @Id
    private UUID id;
    private String contents;
    private LocalDateTime createdDate;

    private UUID userId;

    protected Post(UUID userId, String contents) {
        this.userId = userId;
        this.contents = contents;
        this.id = UUID.randomUUID();
        this.createdDate = LocalDateTime.now();
    }

    public UUID getId() {
        return id;
    }

    public String getContents() {
        return contents;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public UUID getUserId() {
        return userId;
    }

    public void validateBelongsTo(User user) {
        Assert.isTrue(user.getId().equals(this.getUserId()), "Post does not belong to user with email %s".formatted(user.getEmail()));
    }

}
