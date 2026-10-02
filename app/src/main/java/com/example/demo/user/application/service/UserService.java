package com.example.demo.user.application.service;

import com.example.demo.user.infrastructure.in.rest.dto.RegisterRequest;
import com.example.demo.user.domain.port.in.UserUseCase;
import com.example.demo.user.domain.port.out.PasswordEncodePort;
import com.example.demo.user.domain.port.out.UserRepositoryPort;
import com.example.demo.user.domain.model.User;
import java.util.List;
import java.util.Set;

import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService implements UserUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final PasswordEncodePort passwordEncodePort;
    private final Set<String> USER_ROLE = Set.of("ROLE_USER");

    public UserService(UserRepositoryPort userRepositoryPort, @Lazy PasswordEncodePort passwordEncodePort) {
        this.userRepositoryPort = userRepositoryPort;
        this.passwordEncodePort = passwordEncodePort;
    }

    @Override
    @Transactional
    public void registerUser(RegisterRequest request) {

        if (userRepositoryPort.existsByUsername(request.username())) {
            throw new IllegalArgumentException("Username already taken");
        }
        if (!request.rawPassword().equals(request.confirmRawPassword())) {
            throw new IllegalArgumentException("Password has to match");
        }

        User user =
                new User(
                        request.username(),
                        passwordEncodePort.encode(request.rawPassword()),
                        request.email(),
                        USER_ROLE);

        userRepositoryPort.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepositoryPort.getAllUsers();
    }

    @Override
    @Transactional
    public void changeUsername(String newUsername) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = auth.getName();

        User user =
                userRepositoryPort
                        .findByUsername(currentUsername)
                        .orElseThrow(() -> new RuntimeException("User not found"));
        if (userRepositoryPort.existsByUsername(newUsername)) {
            throw new RuntimeException("Username is already taken");
        }

        user.setUsername(newUsername);
        userRepositoryPort.save(user);
    }
}