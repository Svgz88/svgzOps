package com.example.demo.user.infrastructure.in.rest;

import com.example.demo.user.domain.model.User;
import com.example.demo.user.infrastructure.in.rest.dto.ChangeUsernameRequest;
import com.example.demo.user.infrastructure.in.rest.dto.RegisterRequest;
import com.example.demo.user.domain.port.in.UserUseCase;
import com.example.demo.user.infrastructure.in.rest.dto.UserResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserUseCase useCase;

    public UserController(UserUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping("/register")
    // glöm inte att validera null blank max min etc
    public ResponseEntity<String> registerUser(@RequestBody RegisterRequest request) {
        useCase.registerUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body("New user created");
    }

    @PutMapping("/change-username")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> changeUsername(
            @RequestBody ChangeUsernameRequest changeUsernameRequest) {
        useCase.changeUsername(changeUsernameRequest.newUsername());
        return ResponseEntity.status(HttpStatus.ACCEPTED).body("New username changed");
    }

    @GetMapping("/list")
    public ResponseEntity<?> usersList(){
        List<UserResponse> list = useCase.getAllUsers().stream().map(
                user -> new UserResponse(user.getId(), user.getUsername(), user.getEmail(), user.getRoles())
        ).toList();
        return ResponseEntity.status(HttpStatus.OK).body(list);
    }
}
