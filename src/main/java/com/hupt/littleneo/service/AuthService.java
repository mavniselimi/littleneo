package com.hupt.littleneo.service;

import com.hupt.littleneo.dto.AuthResponse;
import com.hupt.littleneo.dto.LoginRequest;
import com.hupt.littleneo.dto.RegisterRequest;
import com.hupt.littleneo.model.User;
import com.hupt.littleneo.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            return AuthResponse.returnWrong(1);
        }

        if (userRepository.existsByUsername(request.getUsername())) {
            return AuthResponse.returnWrong(2);
        }

        User user = new User(
                request.getUsername(),
                request.getEmail(),
                passwordEncoder.encode(request.getPassword()),
                "USER"
        );

        userRepository.save(user);

        return new AuthResponse(true,"Kayıt başarılı",user.getId(),user.getUsername(),user.getEmail(),false);
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail()).orElse(null);

        if (user == null) {
            return AuthResponse.returnWrong(3);
        }

        boolean passwordMatches = passwordEncoder.matches(request.getPassword(), user.getPassword());

        if (!passwordMatches) {
            return AuthResponse.returnWrong(4);
        }

        return new AuthResponse(true,"Giriş başarılı. Hoş geldin " + user.getUsername(),user.getId(),user.getUsername(),user.getEmail(),true);
    }
}