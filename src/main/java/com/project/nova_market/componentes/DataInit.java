package com.project.nova_market.componentes;

import com.project.nova_market.servicios.MarketService;
import com.project.nova_market.servicios.RoleService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInit implements CommandLineRunner {
    /// Inicialización
    private final RoleService roleService;
    private final MarketService marketService;

    public DataInit(RoleService roleService, MarketService marketService) {
        this.roleService = roleService;
        this.marketService = marketService;
    }

    /// Inicializar
    @Override
    public void run(String... args) throws Exception {
        /// ROLES
        String[] roles = {"ADMIN","CLIENT"};

        for (String name: roles) {
            if (!roleService.existsByName(name))
                roleService.createRole(name);
        }

        /// CATEGORÍAS
        String[] categories = {"Electrónica","Ropa","Hogar",
                "Videojuegos","Libros","Bebidas"};

        for (String name : categories) {
            if (!marketService.categoryExistsByName(name)) {
                marketService.createCategory(name);
            }
        }
    }
}
