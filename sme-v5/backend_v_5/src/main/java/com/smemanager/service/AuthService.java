package com.smemanager.service;

import com.smemanager.dto.AuthDto;
import com.smemanager.entity.User;
import com.smemanager.enums.UserRole;
import com.smemanager.repository.UserRepository;
import com.smemanager.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired private UserRepository       userRepo;
    @Autowired private PasswordEncoder      encoder;
    @Autowired private JwtService           jwtService;
    @Autowired private AuthenticationManager authManager;

    public AuthDto.AuthResponse login(AuthDto.LoginRequest req) {
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));
        User user = userRepo.findByEmail(req.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        AuthDto.AuthResponse resp = new AuthDto.AuthResponse();
        resp.setToken(jwtService.generateToken(user));
        resp.setRole(user.getRole().name());
        resp.setFullName(user.getFullName());
        resp.setUserId(user.getId());
        resp.setEmail(user.getEmail());
        return resp;
    }

    public AuthDto.AuthResponse register(AuthDto.RegisterRequest req) {
        if (userRepo.existsByEmail(req.getEmail()))
            throw new IllegalArgumentException("Email already registered: " + req.getEmail());
        User user = new User();
        user.setFullName(req.getFullName());
        user.setEmail(req.getEmail());
        user.setPassword(encoder.encode(req.getPassword()));
        user.setRole(UserRole.valueOf(req.getRole().toUpperCase()));
        user.setDepartment(req.getDepartment());
        user.setPhone(req.getPhone());
        user.setTeamsId(req.getTeamsId());
        user.setActive(true);
        user = userRepo.save(user);
        AuthDto.AuthResponse resp = new AuthDto.AuthResponse();
        resp.setToken(jwtService.generateToken(user));
        resp.setRole(user.getRole().name());
        resp.setFullName(user.getFullName());
        resp.setUserId(user.getId());
        resp.setEmail(user.getEmail());
        return resp;
    }
}
