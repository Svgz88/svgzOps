package com.example.demo.user.domain.model;

import java.util.Set;

public record TokenPayLoad(
        String username, String email, Set<String> roles
) {
}
