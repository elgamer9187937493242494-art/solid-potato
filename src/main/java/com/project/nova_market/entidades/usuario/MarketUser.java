package com.project.nova_market.entidades.usuario;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

@Entity
public class MarketUser implements UserDetails {
    /// Columnas
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_user")
    private Long idUser;

    @NotBlank(message = "El correo electrónico es obligatorio")
    @Column(unique = true, length = 100, nullable = false)
    private String email;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(unique = true, length = 50, nullable = false)
    private String username;

    @NotBlank(message = "La contraseña es es obligatoria")
    @Column(length = 100,nullable = false)
    private String password;

    @Column(name = "register_date", nullable = false)
    private LocalDate registerDate;

    @Column(length = 200)
    private String address;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_role", nullable = false)
    private MarketRole role;

    /// Constructor
    public MarketUser() {}

    /// Métodos
    public void initUser(PasswordEncoder encoder, MarketRole role) {
        setPassword(encoder.encode(getPassword()));
        setRegisterDate(LocalDate.now());
        setRole(role);
    }

    /// Getters
    public Long getIdUser() {
        return idUser;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public @Nullable String getPassword() {
        return password;
    }

    public LocalDate getRegisterDate() {
        return registerDate;
    }

    public String getAddress() {
        return address;
    }

    public MarketRole getRole() {
        return role;
    }

    /// Setter
    public void setIdUser(Long idUser) {
        this.idUser = idUser;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRegisterDate(LocalDate registerDate) {
        this.registerDate = registerDate;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setRole(MarketRole role) {
        this.role = role;
    }

    /// Detalles de usuario
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.getName()));
    }

    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }
}
