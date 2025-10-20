package com.fiap.sprint4.soa_webservices.service.impl;

import com.fiap.sprint4.soa_webservices.domain.dto.LoginRequestDTO;
import com.fiap.sprint4.soa_webservices.domain.dto.LoginResponseDTO;
import com.fiap.sprint4.soa_webservices.domain.dto.RegisterRequestDTO;
import com.fiap.sprint4.soa_webservices.domain.entity.User;
import com.fiap.sprint4.soa_webservices.repository.UserRepository;
import com.fiap.sprint4.soa_webservices.security.JwtUtil;
import com.fiap.sprint4.soa_webservices.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public UserServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public void register(RegisterRequestDTO request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Usuário já existe.");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("ROLE_USER");

        userRepository.save(user);
    }

    @Override
    public LoginResponseDTO login(LoginRequestDTO request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado."));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Senha incorreta.");
        }

        String token = jwtUtil.generateToken(user.getUsername());
        return new LoginResponseDTO(token);
    }
}
