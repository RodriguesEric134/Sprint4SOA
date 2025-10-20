package com.fiap.sprint4.soa_webservices.service;

import com.fiap.sprint4.soa_webservices.domain.dto.LoginRequestDTO;
import com.fiap.sprint4.soa_webservices.domain.dto.LoginResponseDTO;
import com.fiap.sprint4.soa_webservices.domain.dto.RegisterRequestDTO;

public interface UserService {
    void register(RegisterRequestDTO request);
    LoginResponseDTO login(LoginRequestDTO request);
}