package com.fiap.sprint4.soa_webservices.domain.dto;

public class LoginResponseDTO {
    private String token;

    public LoginResponseDTO() {}
    public LoginResponseDTO(String token) {
        this.token = token;
    }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
}
