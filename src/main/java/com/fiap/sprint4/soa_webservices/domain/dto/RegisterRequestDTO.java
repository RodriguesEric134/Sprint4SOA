package com.fiap.sprint4.soa_webservices.domain.dto;

import jakarta.validation.constraints.NotBlank;

public class RegisterRequestDTO {
    @NotBlank
    private String username;
    @NotBlank
    private String password;

    public RegisterRequestDTO() {}
    public RegisterRequestDTO(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
