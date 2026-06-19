package com.nexushr.nexushrbackend.controller;

import com.nexushr.nexushrbackend.dto.LoginRequest;
import com.nexushr.nexushrbackend.dto.LoginResponse;
import com.nexushr.nexushrbackend.service.JwtService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request) {

        String token =
                jwtService.generateToken(request.getUsername());

        return new LoginResponse(token);
    }
}
