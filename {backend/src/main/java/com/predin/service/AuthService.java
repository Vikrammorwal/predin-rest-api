package com.predin.service;

import com.predin.config.JwtUtil;
import com.predin.dto.*;
import com.predin.model.User;
import com.predin.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired private UserRepository userRepo;
    @Autowired private PasswordEncoder encoder;
    @Autowired private AuthenticationManager authManager;
    @Autowired private CustomUserDetailsService uds;
    @Autowired private JwtUtil jwtUtil;

    public AuthResponse register(RegisterRequest req) {
        if (userRepo.existsByEmail(req.getEmail()))
            throw new RuntimeException("Email already registered");
        User user = User.builder()
            .fullName(req.getFullName()).email(req.getEmail())
            .password(encoder.encode(req.getPassword()))
            .phone(req.getPhone()).role(req.getRole().toUpperCase()).isActive(1).build();
        User saved = userRepo.save(user);
        UserDetails ud = uds.loadUserByUsername(saved.getEmail());
        String token = jwtUtil.generateToken(ud, saved.getRole(), saved.getUserId());
        return AuthResponse.builder().token(token).tokenType("Bearer")
            .role(saved.getRole()).userId(saved.getUserId())
            .fullName(saved.getFullName()).email(saved.getEmail())
            .message("Registration successful").build();
    }

    public AuthResponse login(LoginRequest req) {
        try {
            authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));
        } catch (BadCredentialsException e) {
            throw new RuntimeException("Invalid email or password");
        }
        User user = userRepo.findByEmail(req.getEmail()).orElseThrow(() -> new RuntimeException("User not found"));
        UserDetails ud = uds.loadUserByUsername(user.getEmail());
        String token = jwtUtil.generateToken(ud, user.getRole(), user.getUserId());
        return AuthResponse.builder().token(token).tokenType("Bearer")
            .role(user.getRole()).userId(user.getUserId())
            .fullName(user.getFullName()).email(user.getEmail())
            .message("Login successful").build();
    }
}
