package com.fiap.sprint4.soa_webservices.controller;

import com.fiap.sprint4.soa_webservices.domain.dto.LoginRequestDTO;
import com.fiap.sprint4.soa_webservices.domain.dto.LoginResponseDTO;
import com.fiap.sprint4.soa_webservices.domain.dto.RegisterRequestDTO;
import com.fiap.sprint4.soa_webservices.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @Operation(summary = "Registro de novo usuário")
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequestDTO request) {
        userService.register(request);
        return ResponseEntity.ok("Usuário registrado com sucesso.");
    }

    @Operation(summary = "Login do usuário e geração do token JWT")
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO request) {
        return ResponseEntity.ok(userService.login(request));
    }
}
