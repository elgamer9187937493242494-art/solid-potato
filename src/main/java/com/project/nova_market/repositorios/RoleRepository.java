package com.project.nova_market.repositorios;

import com.project.nova_market.entidades.usuario.MarketRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<MarketRole, Integer> {
    Optional<MarketRole> findByName(String username);

    boolean existsByName(String name);
}
