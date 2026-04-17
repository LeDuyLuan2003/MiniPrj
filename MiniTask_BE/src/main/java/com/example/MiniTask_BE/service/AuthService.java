package com.example.MiniTask_BE.service;

import com.example.MiniTask_BE.dto.auth.LoginRequest;
import com.example.MiniTask_BE.dto.auth.LoginResponse;
import com.example.MiniTask_BE.dto.auth.RegisterRequest;
import com.example.MiniTask_BE.dto.auth.RegisterResponse;

public interface AuthService {
    RegisterResponse register(RegisterRequest request);
    LoginResponse login(LoginRequest request);
}
