package com.example.demo.user.application.service;

import com.example.demo.user.domain.port.in.LoginCommand;
import com.example.demo.user.domain.port.in.RegisterUserCommand;
import com.example.demo.user.domain.port.in.UserUseCase;
import com.example.demo.user.domain.port.out.PasswordEncodePort;
import com.example.demo.user.domain.port.out.TokenProviderPort;
import com.example.demo.user.domain.port.out.UserRepositoryPort;
import com.example.demo.user.domain.model.User;
import java.util.List;
import java.util.Set;

import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService implements UserUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final PasswordEncodePort passwordEncodePort;
    private final TokenProviderPort tokenProviderPort;
    private final Set<String> USER_ROLE = Set.of("ROLE_USER");

    public UserService(
            UserRepositoryPort userRepositoryPort,
            @Lazy PasswordEncodePort passwordEncodePort,
            TokenProviderPort tokenProviderPort) {
        this.userRepositoryPort = userRepositoryPort;
        this.passwordEncodePort = passwordEncodePort;
        this.tokenProviderPort = tokenProviderPort;
    }

    @Override
    @Transactional
    public void registerUser(RegisterUserCommand request) {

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

    //TODO: verify emails only.
    @Override
    public String loginUser(LoginCommand loginCommand) {
        //user repo och kontrollera om email finns?
        User authUser = userRepositoryPort.findByEmail(loginCommand.email().trim().toLowerCase())
                .orElseThrow(() -> new BadCredentialsException("Invalid credentials"));

        if (!passwordEncodePort.matches(loginCommand.password(), authUser.getPassword())) {
            throw new BadCredentialsException("Invalid credentials");
        }

        return tokenProviderPort.generateToken(authUser);
    }

    @Override
    public void logoutUser(String username) {
        SecurityContextHolder.clearContext();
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