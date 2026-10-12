package com.example.demo.user.domain.port.in;

import com.example.demo.user.domain.model.User;

import java.util.List;

public interface UserUseCase {
    void registerUser(RegisterUserCommand registerUserCommand);

    String loginUser(LoginCommand loginCommand);

    void logoutUser(String username);

    List<User> getAllUsers();

    void changeUsername(String newUsername);
}