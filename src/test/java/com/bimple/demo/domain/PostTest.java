package com.bimple.demo.domain;


import com.bimple.demo.exceptions.UnauthorizedException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PostTest {

    Post post;
    User user;

    @BeforeEach
    void setup() {
        user = new User("test@email.com");
        post = user.createPost("I dont like my code and it's painful debugging my own code");
    }

    @Test
    void givenPost_WhenUserHasCreated_thenDoNothing() {
        Assertions.assertDoesNotThrow(() -> post.validateBelongsTo(user));
    }

    @Test
    void givenPost_WhenUserHasNotCreated_thenThrow() {
        User userA = new User("userA@email.com");

        Assertions.assertThrows(UnauthorizedException.class, () -> post.validateBelongsTo(userA));
    }

}