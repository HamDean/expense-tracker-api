package com.hamdeen.expensetrackerapi.services;

import com.hamdeen.expensetrackerapi.dtos.UserDto;
import com.hamdeen.expensetrackerapi.mappers.UserMapper;
import com.hamdeen.expensetrackerapi.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@AllArgsConstructor
public class UserService implements UserDetailsService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        var user = userRepository.findUserByEmail(email).orElseThrow(() -> new UsernameNotFoundException("User not found"));
        return new User(
                user.getEmail(),
                user.getPassword(),
                Collections.emptyList()
        );
    }

    public UserDto getCurrentUserDto() {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        var userId = Long.valueOf(auth.getPrincipal().toString());
        return userMapper.toUserDto(userRepository.findById(userId).orElseThrow());
    }

    public com.hamdeen.expensetrackerapi.entities.User getCurrentUser () {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        var userId = Long.valueOf(auth.getPrincipal().toString());
        var user = userRepository.findById(userId).orElse(null); // TODO - throw user not found exception when it's null
        return user;
    }
}
