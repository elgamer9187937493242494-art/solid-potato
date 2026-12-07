package com.project.nova_market.servicios;

import com.project.nova_market.entidades.usuario.MarketRole;
import com.project.nova_market.repositorios.RoleRepository;
import org.springframework.stereotype.Service;

@Service
public class RoleService {
    /// Repositorio
    private final RoleRepository repository;

    public RoleService(RoleRepository repository) {
        this.repository = repository;
    }

    /// Métodos
    public void createRole(String name) {
        repository.save(new MarketRole(name));
    }

    public MarketRole getByName(String name) {
        return repository.findByName(name).orElseThrow(() ->
                new RuntimeException("Rol no encontrado: " + name));
    }

    public boolean existsByName(String name) {
        return repository.existsByName(name);
    }
}
