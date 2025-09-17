package com.bookstore.bookstore.security.controllers;
import com.bookstore.bookstore.security.dtos.LoginResponse;
import com.bookstore.bookstore.security.dtos.LoginUserDto;
import com.bookstore.bookstore.security.dtos.RegisterResponse;
import com.bookstore.bookstore.security.dtos.RegisterUserDto;
import com.bookstore.bookstore.security.entities.RefreshToken;
import com.bookstore.bookstore.security.entities.User;
import com.bookstore.bookstore.security.repositories.RefreshTokenRepository;
import com.bookstore.bookstore.security.services.AuthenticationService;
import com.bookstore.bookstore.security.services.JwtService;
import com.bookstore.bookstore.security.services.RefreshTokenService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RequestMapping("/auth")
@RestController
@CrossOrigin(origins =" http://localhost:55788")

public class AuthenticationController {
    private final JwtService jwtService;
    private final AuthenticationService authenticationService;
    private final RefreshTokenRepository refreshTokenRepository;
    private final RefreshTokenService refreshTokenService;
    private final JwtService jwtUtils;

    public AuthenticationController(JwtService jwtService, AuthenticationService authenticationService, RefreshTokenRepository refreshTokenRepository, RefreshTokenService refreshTokenService, JwtService jwtUtils) {
        this.jwtService = jwtService;
        this.authenticationService = authenticationService;
        this.refreshTokenRepository = refreshTokenRepository;
        this.refreshTokenService = refreshTokenService;
        this.jwtUtils = jwtUtils;
    }

    @PostMapping("/signup")
    public ResponseEntity<RegisterResponse> register(@RequestBody RegisterUserDto registerUserDto) {
      RegisterResponse registeredUser = authenticationService.signup(registerUserDto);
        return ResponseEntity.ok(registeredUser);
    }

    @PostMapping("/login")
    public ResponseEntity<?> authenticate(@RequestBody LoginUserDto loginUserDto) {
        User authenticatedUser = authenticationService.authenticate(loginUserDto);

        String jwtToken = jwtService.generateToken(authenticatedUser);

        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setToken(jwtToken);
      loginResponse.setExpiresIn(jwtService.getExpirationTime());

//        RefreshToken refreshToken=refreshTokenService.createRefreshToken(authenticatedUser.getId());
//        String accessToken=loginResponse.getToken();
//
//        return Map.    of(
//                "accessToken", accessToken,
//                "refreshToken", refreshToken.getToken()
//        );
        return ResponseEntity.ok(loginResponse);
    }
    @PostMapping("/refresh")
    public ResponseEntity<?> refreshToken(@RequestBody Map<String, String> payload) {
        String requestToken = payload.get("refreshToken");
        return refreshTokenRepository.findByToken(requestToken)
                .map(token -> {
                    if (refreshTokenService.isTokenExpired(token)) {
                        refreshTokenRepository.delete(token);
                        return ResponseEntity.badRequest().body("Refresh token expired. Please login again.");
                    }
                    String newJwt = jwtUtils.generateToken(token.getUser());
                    return ResponseEntity.ok(Map.of("token", newJwt));
                })
                .orElse(ResponseEntity.badRequest().body("Invalid refresh token."));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logoutUser(@RequestBody Map<String, String> payload) {
        String requestToken = payload.get("refreshToken");

        if (requestToken == null || requestToken.isBlank()) {
            return ResponseEntity.badRequest().body("Refresh token is required.");
        }

        return refreshTokenRepository.findByToken(requestToken)
                .map(token -> {
                    refreshTokenRepository.delete(token);
                    return ResponseEntity.ok("Logged out successfully.");
                })
                .orElse(ResponseEntity.badRequest().body("Invalid refresh token."));
    }
}