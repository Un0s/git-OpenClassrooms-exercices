package com.chatop.auth.service;

import java.util.Locale;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.chatop.auth.dto.AuthResponse;
import com.chatop.auth.dto.LoginRequest;
import com.chatop.auth.dto.MeResponse;
import com.chatop.auth.dto.RegisterRequest;
import com.chatop.auth.security.JwtService;
import com.chatop.exception.EmailAlreadyUsedException;
import com.chatop.user.entity.User;
import com.chatop.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        String email = normalizeEmail(request.email());

        if (userRepository.existsByEmail(email)) {
            throw new EmailAlreadyUsedException();
        }

        User user = new User(
            email,
            request.name().trim(),
            passwordEncoder.encode(request.password())
        );

        User savedUser = userRepository.save(user);
        return new AuthResponse(jwtService.generateToken(savedUser.getEmail()));
    }

    public AuthResponse login(LoginRequest request) {
        String email = normalizeEmail(request.email());

        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(email, request.password())
        );

        return new AuthResponse(jwtService.generateToken(email));
    }

    @Transactional(readOnly = true)
    public MeResponse getCurrentUser(String email) {
        User user = userRepository.findByEmail(normalizeEmail(email))
            .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return MeResponse.from(user);
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}