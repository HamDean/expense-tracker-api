package com.hamdeen.expensetrackerapi.controllers;

import com.hamdeen.expensetrackerapi.dtos.LoginUserRequest;
import com.hamdeen.expensetrackerapi.dtos.RegisterUserRequest;
import com.hamdeen.expensetrackerapi.dtos.UserDto;
import com.hamdeen.expensetrackerapi.services.AuthService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UserDto> registerUser(
            @Valid @RequestBody RegisterUserRequest request
    ) {
       var userDto = authService.registerUser(request);
       return ResponseEntity.ok(userDto);
    }

    @PostMapping("/login")
    public ResponseEntity<Void> loginUser(
            @Valid @RequestBody LoginUserRequest request
    ) {
        return ResponseEntity.ok().build();
    }
}
