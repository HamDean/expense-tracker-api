package com.hamdeen.expensetrackerapi.services;

import com.hamdeen.expensetrackerapi.configs.SecurityConfig;
import com.hamdeen.expensetrackerapi.dtos.RegisterUserRequest;
import com.hamdeen.expensetrackerapi.dtos.UserDto;
import com.hamdeen.expensetrackerapi.entities.User;
import com.hamdeen.expensetrackerapi.mappers.UserMapper;
import com.hamdeen.expensetrackerapi.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Date;

@Service
@AllArgsConstructor
public class AuthService {
    private final SecurityConfig securityConfig;
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserDto registerUser(RegisterUserRequest request) {
        var user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPassword(securityConfig.passwordEncoder().encode(request.getPassword()));
        user.setCreatedAt(LocalDateTime.now());

        userRepository.save(user);

        return userMapper.toUserDto(user);
    }
}
