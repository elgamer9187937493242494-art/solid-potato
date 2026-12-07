package com.project.nova_market.entidades.usuario;

import jakarta.persistence.*;

@Entity
public class MarketRole {
    /// Columnas
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false)
    private String name;

    /// Constructor
    public MarketRole(String name) {
        this.name = name;
    }

    public MarketRole() {}

    /// Getters y setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
