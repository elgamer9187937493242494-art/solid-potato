package com.project.nova_market.entidades.tienda;

import jakarta.persistence.*;

@Entity
public class MarketCategory {
    /// Columnas
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_category")
    private Integer idCategory;

    @Column(length = 50, unique = true, nullable = false)
    private String name;

    @Column(length = 500)
    private String svg = "";

    /// Constructor
    public MarketCategory() {}

    public MarketCategory(String name) {
        this.name = name;
    }

    /// Getter y setter
    public Integer getIdCategory() {
        return idCategory;
    }

    public void setIdCategory(Integer idCategory) {
        this.idCategory = idCategory;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSvg() {
        return svg;
    }

    public void setSvg(String svg) {
        this.svg = svg;
    }
}
