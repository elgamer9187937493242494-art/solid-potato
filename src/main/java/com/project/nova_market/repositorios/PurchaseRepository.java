package com.project.nova_market.repositorios;

import com.project.nova_market.entidades.tienda.MarketProduct;
import com.project.nova_market.entidades.tienda.MarketPurchase;
import com.project.nova_market.entidades.tienda.PurchaseStatus;
import com.project.nova_market.entidades.usuario.MarketUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PurchaseRepository extends JpaRepository<MarketPurchase, Long> {
    List<MarketPurchase> findByUserAndPDetails_Status(MarketUser user, PurchaseStatus status);

    Optional<MarketPurchase> findByUserAndProductAndPDetails_Status(MarketUser user,
            MarketProduct product, PurchaseStatus status);
}
