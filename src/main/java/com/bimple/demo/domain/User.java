package com.bimple.demo.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.util.UUID;

@Entity
public class User {

    @Id
    private UUID id;
    private String email;

    public User(String email) {
        this.id = UUID.randomUUID();
        this.email = email;
    }

    public Post createPost(String message){
        return new Post(this.id, message);
    }

    public String getEmail() {
        return email;
    }

    public UUID getId() {
        return id;
    }
}
