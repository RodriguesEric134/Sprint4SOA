package com.fiap.sprint4.soa_webservices.repository;

import com.fiap.sprint4.soa_webservices.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
