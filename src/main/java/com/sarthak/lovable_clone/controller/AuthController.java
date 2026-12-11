package com.sarthak.lovable_clone.controller;

import com.sarthak.lovable_clone.dto.auth.AuthResponse;
import com.sarthak.lovable_clone.dto.auth.LoginRequest;
import com.sarthak.lovable_clone.dto.auth.SignUpRequest;
import com.sarthak.lovable_clone.dto.auth.UserProfileResponse;
import com.sarthak.lovable_clone.service.AuthService;
import com.sarthak.lovable_clone.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(@RequestBody @Valid SignUpRequest request){
        return ResponseEntity.ok(authService.signup(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody @Valid LoginRequest request){
        return ResponseEntity.ok(authService.login(request));
    }

    @GetMapping("/me")
    public ResponseEntity<UserProfileResponse> getProfile() {
        Long userId = 1L;
        return ResponseEntity.ok(userService.getProfile(userId));
    }
}
