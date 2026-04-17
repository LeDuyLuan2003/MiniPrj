package com.example.MiniTask_BE.dto.auth;

import lombok.Data;

@Data
public class RegisterResponse {
    private String name;
    private String email;
    private String role;
}
