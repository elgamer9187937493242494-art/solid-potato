package com.project.nova_market.controladores;

import com.project.nova_market.entidades.tienda.MarketProduct;
import com.project.nova_market.servicios.MarketService;
import com.project.nova_market.servicios.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {
    /// Inicialización
    private final UserService userService;
    private final MarketService marketService;

    public AdminController(UserService userService, MarketService marketService) {
        this.userService = userService;
        this.marketService = marketService;
    }

    /// GETs
    @GetMapping
    public String panel(Model model) {
        model.addAttribute("totalUsers", userService.countUsers());
        model.addAttribute("totalProducts", marketService.countProducts());
        model.addAttribute("activeProducts", marketService.countActiveProducts());
        model.addAttribute("inactiveProducts", marketService.countInactiveProducts());
        return "admin/panel";
    }

    @GetMapping("/users")
    public String users(Model model) {
        model.addAttribute("users", userService.listAll());
        return "admin/panel-users";
    }

    @GetMapping("/products")
    public String products(Model model, @RequestParam(required = false) String status) {
        List<MarketProduct> products;

        if (status == null) status = "all";

        products = switch (status) {
            case "active" -> marketService.listProducts();
            case "inactive" -> marketService.listInactiveProducts();
            default -> marketService.listAllProducts();
        };

        model.addAttribute("products", products);
        return "admin/panel-products";
    }

    /// POSTs
    @PostMapping("/products/{id}/toggle")
    public String toggleProduct(@PathVariable Long id) {
        marketService.toggleProduct(id);
        return "redirect:/admin/products";
    }

    @PostMapping("/products/{id}/stand-out")
    public String toggleOutstanding(@PathVariable Long id) {
        marketService.toggleOutstanding(id);
        return "redirect:/admin/products";
    }
}
