package com.project.nova_market.repositorios;

import com.project.nova_market.entidades.tienda.MarketCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<MarketCategory, Integer> {
    boolean existsByName(String name);
}
