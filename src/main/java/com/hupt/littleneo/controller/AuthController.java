package com.hupt.littleneo.controller;

import com.hupt.littleneo.dto.AuthResponse;
import com.hupt.littleneo.dto.LoginRequest;
import com.hupt.littleneo.dto.RegisterRequest;
import com.hupt.littleneo.service.AuthService;
import com.hupt.littleneo.service.JwtService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;


    public AuthController(AuthService authService,JwtService jwtService) {
        this.authService = authService;
        this.jwtService = jwtService;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Auth controller çalışıyor";
    }

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request,HttpServletResponse response) {
        AuthResponse authResponse = authService.login(request);

        if (!authResponse.isSuccess()) {
            return authResponse;
        }

        String token = jwtService.generateToken(authResponse.getEmail());

        Cookie cookie = new Cookie("authToken", token);
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        cookie.setMaxAge(24 * 60 * 60);

        // local development için false olabilir
        // production'da HTTPS altında true yap
        cookie.setSecure(false);

        response.addCookie(cookie);

        return authResponse;
    }

    @PostMapping("/logout")
    public AuthResponse logout(HttpServletResponse response) {
        Cookie cookie = new Cookie("authToken", "");
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        cookie.setMaxAge(0);
        cookie.setSecure(false);

        response.addCookie(cookie);

        return new AuthResponse(true, "Logout successful", null, null, null, false);
    }

}