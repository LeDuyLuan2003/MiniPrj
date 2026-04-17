package com.example.MiniTask_BE.service.impl;

import com.example.MiniTask_BE.config.JwtUtil;
import com.example.MiniTask_BE.dto.auth.LoginRequest;
import com.example.MiniTask_BE.dto.auth.LoginResponse;
import com.example.MiniTask_BE.dto.auth.RegisterRequest;
import com.example.MiniTask_BE.dto.auth.RegisterResponse;
import com.example.MiniTask_BE.entity.User;
import com.example.MiniTask_BE.mapper.UserMapper;
import com.example.MiniTask_BE.repository.UserRepository;
import com.example.MiniTask_BE.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@RequiredArgsConstructor
@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserDetailsService userDetailsService;

        @Override
        @Transactional
        public RegisterResponse register(RegisterRequest request) {
            if(userRepository.existsByEmail(request.getEmail())) {
                throw new RuntimeException("Email already exists");
            }
            User user = new User();
            user.setEmail(request.getEmail());
            user.setPassword(passwordEncoder.encode(request.getPassword()));
            user.setName(request.getName());
            User savedUser = userRepository.save(user);
            return userMapper.toRegisterResponse(savedUser);
        }

        @Override

        public LoginResponse login(LoginRequest request) {

            try{
                //1. Authenticate the user using AuthenticationManager
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
                );
                //2. Generate jwt token
                UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
                String accessToken = jwtUtil.generateToken(userDetails);
                LocalDateTime expire = jwtUtil.getExpirationTime();
                //3. Return the token and expiration time in the response
                return new LoginResponse(accessToken, expire);

            }catch(BadCredentialsException e){
                throw new RuntimeException("Invalid email or password");
            }

        }

}
