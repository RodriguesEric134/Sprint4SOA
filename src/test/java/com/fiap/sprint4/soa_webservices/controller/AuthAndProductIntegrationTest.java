package com.fiap.sprint4.soa_webservices.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fiap.sprint4.soa_webservices.domain.dto.LoginRequestDTO;
import com.fiap.sprint4.soa_webservices.domain.dto.RegisterRequestDTO;
import com.fiap.sprint4.soa_webservices.domain.dto.ProductDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class AuthAndProductIntegrationTest {

    @Autowired MockMvc mockMvc;
    @Autowired ObjectMapper objectMapper;

    @Test
    void fluxoCompleto_deveRegistrarLogarECriarProduto() throws Exception {
        // 1) register
        var register = new RegisterRequestDTO("userit", "123456");
        mockMvc.perform(post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(register)))
                .andExpect(status().isOk());

        // 2) login -> extrai token
        var login = new LoginRequestDTO("userit", "123456");
        String token = mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(login)))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        // body é {"token":"..."} — pega só o valor
        token = objectMapper.readTree(token).get("token").asText();

        // 3) cria produto com Bearer token
        var dto = new ProductDTO(null, "Teclado IT", 100.0, "Teste");
        mockMvc.perform(post("/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + token)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"));
    }
}
