package com.project.nova_market.repositorios;

import com.project.nova_market.entidades.tienda.MarketProduct;
import com.project.nova_market.entidades.usuario.MarketUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<MarketProduct, Long> {
    long countByActiveTrue();

    long countByActiveFalse();

    List<MarketProduct> findByActiveTrue();

    List<MarketProduct> findByActiveFalse();

    List<MarketProduct> findByUserAndActiveTrue(MarketUser user);

    List<MarketProduct> findByOutstandingTrueAndActiveTrue();

    List<MarketProduct> findByCategory_IdCategoryAndActiveTrue(Integer idCategory);
}
