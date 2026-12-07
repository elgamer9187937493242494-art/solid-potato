package com.project.nova_market.repositorios;

import com.project.nova_market.entidades.usuario.MarketUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<MarketUser, Long> {
    @Query("""
        SELECT u FROM MarketUser u
        JOIN FETCH u.role
        WHERE u.username = :username
    """)
    Optional<MarketUser> findByUsername(String username);

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);
}
