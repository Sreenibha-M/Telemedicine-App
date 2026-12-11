package com.sreenibha.telemedicine.auth.dto;

import com.sreenibha.telemedicine.auth.AuthService;
import com.sreenibha.telemedicine.auth.dto.LoginRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    private final JwtService jwtService;

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);

    }

    @GetMapping("/validate")
    public String validateToken(
            @RequestHeader("Authorization")
            String authHeader) {

        String token = authHeader.replace("Bearer ", "");


        return jwtService.extractEmail(token);
    }
    @GetMapping("/profile")
    public String profile() {
        return "Protected Endpoint Accessed";
    }
}