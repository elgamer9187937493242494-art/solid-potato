package com.project.nova_market.entidades.tienda;

import com.project.nova_market.entidades.usuario.MarketUser;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class MarketPurchase {
    /// Columnas
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_user", nullable = false)
    private MarketUser user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_product", nullable = false)
    private MarketProduct product;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_details", nullable = false)
    private MarketPDetails pDetails;

    /// Constructor
    public MarketPurchase() {}

    /// Métodos
    public void initPurchase(MarketUser user, MarketProduct product, MarketPDetails pDetails) {
        setUser(user);
        setProduct(product);
        setpDetails(pDetails);
    }

    @Transient
    public BigDecimal getSubtotal() {
        BigDecimal price = pDetails.getPrice();
        if (price == null) return product.getPrice().multiply
                (BigDecimal.valueOf(pDetails.getCount()));
        return price.multiply
                (BigDecimal.valueOf(pDetails.getCount()));
    }

    /// Getter y setter
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public MarketUser getUser() {
        return user;
    }

    public void setUser(MarketUser user) {
        this.user = user;
    }

    public MarketProduct getProduct() {
        return product;
    }

    public void setProduct(MarketProduct product) {
        this.product = product;
    }

    public MarketPDetails getpDetails() {
        return pDetails;
    }

    public void setpDetails(MarketPDetails pDetails) {
        this.pDetails = pDetails;
    }
}
