package com.manas.restaurant_api.controller;

import com.manas.restaurant_api.dto.JwtResponse;
import com.manas.restaurant_api.dto.LoginRequest;
import com.manas.restaurant_api.dto.RegisterRequestDTO;
import com.manas.restaurant_api.entity.User;
import com.manas.restaurant_api.security.JwtTokenUtil;
import com.manas.restaurant_api.service.RefreshTokenService;
import com.manas.restaurant_api.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final JwtTokenUtil jwtTokenUtil;
    private final UserService userService;
    private final RefreshTokenService refreshTokenService;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        // Validate credentials
        User user = userService.authenticate(request.getUsername(), request.getPassword());

        if (user != null) {
            String accessToken = jwtTokenUtil.generateAccessToken(user);
            String refreshToken = jwtTokenUtil.generateRefreshToken(user);

            // Store refresh token in database with expiry
            refreshTokenService.saveRefreshToken(user.getId(), refreshToken);

            return ResponseEntity.ok(new JwtResponse(accessToken, refreshToken));
        }
        return ResponseEntity.status(401).body("Invalid credentials");
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequestDTO request) {
        // Check if user exists
        if (userService.existsByUsername(request.getUsername())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Username already exists");
        }

        // Create user
        User newUser = new User();
        newUser.setUsername(request.getUsername());

        String salt = java.util.UUID.randomUUID().toString();
        String saltedPassword = request.getPassword() + salt;
        newUser.setPassword(passwordEncoder.encode(request.getPassword()));
//        newUser.setSalt(salt);

        newUser.setRoles(request.getRoles() != null ? request.getRoles() : List.of("ROLE_CUSTOMER"));


        userService.saveUser(newUser);

        return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully");
    }

}
