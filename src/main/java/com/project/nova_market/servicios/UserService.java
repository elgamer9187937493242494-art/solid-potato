package com.project.nova_market.servicios;

import com.project.nova_market.entidades.usuario.MarketUser;
import com.project.nova_market.repositorios.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService implements UserDetailsService {
    /// Repositorio
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    /// Métodos
    public long countUsers() {
        return repository.count();
    }

    public MarketUser register(MarketUser user) {
        return repository.save(user);
    }

    @Transactional
    public void update(MarketUser user, String username, String address) {
        user.setUsername(username);
        user.setAddress(address);
    }

    public List<MarketUser> listAll() {
        return repository.findAll();
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return repository.findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "Usuario no encontrado: " + username
                        )
                );
    }

    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    public boolean existsByUsername(String username) {
        return repository.existsByUsername(username);
    }
}
