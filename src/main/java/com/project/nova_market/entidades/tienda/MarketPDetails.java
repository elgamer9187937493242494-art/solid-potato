package com.project.nova_market.entidades.tienda;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "market_pdetail")
public class MarketPDetails {
    /// Columnas
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private Integer count;

    @Column(name = "purchase_date", nullable = false)
    private LocalDate purchaseDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PurchaseStatus status;

    /// Constructor
    public MarketPDetails() {}

    /// Métodos
    public void initDetail(int count) {
        initDetail(count,null);
    }

    public void initDetail(int count, BigDecimal price) {
        setPurchaseDate(LocalDate.now());
        setCount(count);
        setPrice(price);
        setStatus(PurchaseStatus.PENDING);
    }

    /// Getters
    public Long getId() {
        return id;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Integer getCount() {
        return count;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public PurchaseStatus getStatus() {
        return status;
    }

    /// Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public void setStatus(PurchaseStatus status) {
        this.status = status;
    }
}
