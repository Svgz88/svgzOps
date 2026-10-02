package com.example.demo.user.domain.port.in;

import com.example.demo.user.domain.model.User;
import com.example.demo.user.infrastructure.in.rest.dto.RegisterRequest;

import java.util.List;

public interface UserUseCase {
    void registerUser(RegisterRequest request);

    List<User> getAllUsers();

    void changeUsername(String newUsername);
}
