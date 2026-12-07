package com.project.nova_market.entidades.tienda;

import com.project.nova_market.entidades.usuario.MarketUser;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

@Entity
public class MarketProduct {
    /// Columnas
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_product")
    private Long idProduct;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_user", nullable = false)
    private MarketUser user;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(length = 75, nullable = false)
    private String name;

    @Size(max = 300, message = "La descripción no puede superar 300 caracteres")
    @Column(length = 300)
    private String description;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a cero")
    @Digits(integer = 8, fraction = 2)
    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal price;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_category", nullable = false)
    private MarketCategory category;

    @NotNull(message = "El stock es obligatorio")
    @Min(value = 1, message = "Debe haber al menos una unidad")
    @Column(nullable = false)
    private Integer stock = 1;

    @Column(length = 500)
    private String image = "";

    @Column(nullable = false)
    private Boolean outstanding = false;

    @Column(nullable = false)
    private Boolean active = true;

    /// Constructor
    public MarketProduct() {}

    /// Métodos
    public void initProduct(MarketUser user, MarketCategory category) {
        if (user == null) throw new IllegalArgumentException("El usuario no esta iniciado");
        if (category == null) throw new IllegalArgumentException("La categoría no existe");
        setUser(user); setCategory(category);
    }

    /// Getters
    public Long getIdProduct() {
        return idProduct;
    }

    public MarketUser getUser() {
        return user;
    }

    public MarketCategory getCategory() {
        return category;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Integer getStock() {
        return stock;
    }

    public String getImage() {
        return image;
    }

    public Boolean getOutstanding() {
        return outstanding;
    }

    public Boolean getActive() {
        return active;
    }

    /// Setters
    public void setIdProduct(Long idProduct) {
        this.idProduct = idProduct;
    }

    public void setUser(MarketUser user) {
        this.user = user;
    }

    public void setCategory(MarketCategory category) {
        this.category = category;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public void setOutstanding(Boolean outstanding) {
        this.outstanding = outstanding;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}
