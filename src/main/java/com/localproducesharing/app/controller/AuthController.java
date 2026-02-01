package com.localproducesharing.app.controller;

import com.localproducesharing.app.model.LoginRequest;
import com.localproducesharing.app.model.LoginResponse;
import com.localproducesharing.app.model.RefreshTokenRequest;
import com.localproducesharing.app.model.UserRequest;
import com.localproducesharing.app.model.UserResponse;
import com.localproducesharing.app.service.AuthService;
import com.localproducesharing.app.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final UserService userService;

    public AuthController(AuthService authService,
                          UserService userService) {
        this.authService = authService;
        this.userService = userService;
    }

    // 🔓 LOGIN
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {

        LoginResponse response = authService.login(
                request.getEmail(),
                request.getPassword()
        );

        return ResponseEntity.ok(response);
    }

    // 🔄 REFRESH
    @PostMapping("/refresh")
    public ResponseEntity<LoginResponse> refresh(
            @RequestBody RefreshTokenRequest request) {

        LoginResponse response =
                authService.refresh(request.getRefreshToken());

        return ResponseEntity.ok(response);
    }

    // 🔓 REGISTER
    @PostMapping("/register")
    public UserResponse register(
            @Valid @RequestBody UserRequest request) {

        return userService.registerUser(request);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(Authentication authentication) {

        String email = authentication.getName();
        authService.logout(email);

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/confirm")
    public ResponseEntity<String> confirmEmail(@RequestParam String code) {

        userService.confirmEmail(code);
        return ResponseEntity.ok("Email verified successfully");
    }


}
