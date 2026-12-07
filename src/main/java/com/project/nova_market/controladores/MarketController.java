package com.project.nova_market.controladores;

import com.project.nova_market.entidades.tienda.MarketPurchase;
import com.project.nova_market.entidades.usuario.MarketUser;
import com.project.nova_market.servicios.MarketService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class MarketController {
    /// Inicialización
    private final MarketService service;

    public MarketController(MarketService service) {
        this.service = service;
    }

    /// GETs
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("categories",service.listCategories());
        model.addAttribute("products", service.listOutstandingProducts());
        return "index";
    }

    @GetMapping("/catalog")
    public String catalog(Model model) {
        model.addAttribute("products",service.listProducts());
        model.addAttribute("categories",service.listCategories());
        model.addAttribute("selectedCategory",null);
        return "catalog";
    }

    @GetMapping("/catalog/{id}")
    public String catalog(Model model, @PathVariable Integer id) {
        model.addAttribute("products",service
                .listProductsByCategory(id));
        model.addAttribute("categories",service.listCategories());
        model.addAttribute("selectedCategory",id);
        return "catalog";
    }

    @GetMapping("/catalog/search")
    public String catalog(Model model, @RequestParam String string) {
        if (string.isBlank()) return "redirect:/catalog";

        model.addAttribute("products",service
                .listProductsByString(string));
        model.addAttribute("categories",service.listCategories());
        model.addAttribute("selectedCategory",null);
        model.addAttribute("searchTerm", string);
        return "catalog";
    }

    @GetMapping("/catalog/{id}/search")
    public String catalog(Model model, @PathVariable Integer id, @RequestParam String string) {
        if (string.isBlank()) return "redirect:/catalog/" + id;

        model.addAttribute("products",service
                .listProductsByString(string,service
                        .listProductsByCategory(id)));
        model.addAttribute("categories",service.listCategories());
        model.addAttribute("selectedCategory",id);
        model.addAttribute("searchTerm", string);
        return "catalog";
    }

    /// POSTs
    @PostMapping("/buy")
    public String buy(@AuthenticationPrincipal MarketUser user, @RequestParam Long idProduct,
            HttpServletRequest request, RedirectAttributes redirectAttributes) {

        try {service.addToKart(user,idProduct);}
        catch (IllegalArgumentException e) {redirectAttributes
                .addFlashAttribute("msg", e.getMessage());}

        String referer = request.getHeader("Referer");
        return "redirect:" + (referer != null ? referer : "/catalog");
    }

    @PostMapping("/pay")
    public String pay(@RequestParam Long idProduct,
            @AuthenticationPrincipal MarketUser user, RedirectAttributes redirectAttributes) {

        try {service.pay(user,idProduct);}
        catch (IllegalArgumentException e) {redirectAttributes
                .addFlashAttribute("msg", e.getMessage());}
        return "redirect:/profile/buy&sell";
    }

    @PostMapping("/pay-all")
    public String payAll(@AuthenticationPrincipal MarketUser user, RedirectAttributes redirectAttributes) {
        List<MarketPurchase> kart = service.getKart(user);

        try {
            for (MarketPurchase purchase: kart)
                service.pay(user,purchase.getProduct().getIdProduct());
        } catch (IllegalArgumentException e) {redirectAttributes
                .addFlashAttribute("msg", e.getMessage());}
        return "redirect:/profile/buy&sell";
    }

    @PostMapping("/set-count")
    public String setCount(@RequestParam Long idProduct, @RequestParam Integer count,
            @AuthenticationPrincipal MarketUser user, RedirectAttributes redirectAttributes) {

        try {service.setCount(user, idProduct, count);}
        catch (IllegalArgumentException e) {redirectAttributes
                .addFlashAttribute("msg", e.getMessage());}
        return "redirect:/profile/buy&sell";
    }
}
