package com.sarthak.lovable_clone.service;

import com.sarthak.lovable_clone.dto.auth.AuthResponse;
import com.sarthak.lovable_clone.dto.auth.LoginRequest;
import com.sarthak.lovable_clone.dto.auth.SignUpRequest;

public interface AuthService {
    AuthResponse signup(SignUpRequest request);

    AuthResponse login(LoginRequest request);
}
