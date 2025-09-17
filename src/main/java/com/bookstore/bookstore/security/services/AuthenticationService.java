package com.bookstore.bookstore.security.services;

import com.bookstore.bookstore.security.dtos.LoginUserDto;
import com.bookstore.bookstore.security.dtos.RegisterResponse;
import com.bookstore.bookstore.security.dtos.RegisterUserDto;
import com.bookstore.bookstore.security.entities.Role;
import com.bookstore.bookstore.security.entities.RoleEnum;
import com.bookstore.bookstore.security.entities.User;
import com.bookstore.bookstore.security.repositories.RoleRepository;
import com.bookstore.bookstore.security.repositories.UserRepository;
import jakarta.servlet.Registration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthenticationService {
    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;
    private final RoleRepository roleRepository;

    public AuthenticationService(
            UserRepository userRepository,
            AuthenticationManager authenticationManager,
            PasswordEncoder passwordEncoder, RoleRepository roleRepository
    ) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.roleRepository = roleRepository;
    }

    public RegisterResponse signup(RegisterUserDto input) {
        Optional<Role> optionalRole = roleRepository.findByName(RoleEnum.USER);
        if (!optionalRole.isPresent()) {
            throw new RuntimeException("User role not found");
        }

        User user = new User();
        user.setFullName(input.getFullName());
        user.setEmail(input.getEmail());
        user.setPassword(passwordEncoder.encode(input.getPassword()));
        user.setRole(optionalRole.get());

        User savedUser = userRepository.save(user);

        RegisterResponse response = new RegisterResponse();
        response.setId(savedUser.getId());
        response.setFullName(savedUser.getFullName());
        response.setEmail(savedUser.getEmail());
        response.setRole(savedUser.getRole().getName().name());
        response.setCreatedAt(savedUser.getCreatedAt());

        return response;
    }
    public User authenticate(LoginUserDto input) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        input.getEmail(),
                        input.getPassword()
                )
        );

        return userRepository.findByEmail(input.getEmail())
                .orElseThrow();
    }
}