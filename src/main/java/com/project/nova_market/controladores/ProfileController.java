package com.project.nova_market.controladores;

import com.project.nova_market.entidades.tienda.MarketCategory;
import com.project.nova_market.entidades.tienda.MarketProduct;
import com.project.nova_market.entidades.tienda.MarketPurchase;
import com.project.nova_market.entidades.usuario.MarketUser;
import com.project.nova_market.servicios.MarketService;
import com.project.nova_market.servicios.UserService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/profile")
public class ProfileController {
    /// Inicialización
    private final UserService userService;
    private final MarketService marketService;

    public ProfileController(UserService userService, MarketService marketService) {
        this.userService = userService;
        this.marketService = marketService;
    }

    /// GETs
    @GetMapping("/me")
    public String me(Model model, @AuthenticationPrincipal MarketUser user) {
        model.addAttribute("username", user.getUsername());
        model.addAttribute("email", user.getEmail());
        model.addAttribute("address", user.getAddress());
        model.addAttribute("role", user.getRole().getName());

        return "profile/me";
    }

    @GetMapping("/buy&sell")
    public String buySell(Model model, @AuthenticationPrincipal MarketUser user) {
        List<MarketPurchase> kart = marketService.getKart(user);
        List<MarketPurchase> history = marketService.getHistory(user);

        model.addAttribute("kart",kart);
        model.addAttribute("total",
                marketService.totalFrom(kart));

        model.addAttribute("history",history);

        model.addAttribute("sells",marketService.getSells(user));
        return "profile/buy&sell";
    }

    @GetMapping("/post")
    public String post(Model model, @AuthenticationPrincipal MarketUser user) {
        model.addAttribute("sellerUsername",user.getUsername());
        model.addAttribute("sellerEmail",user.getEmail());
        model.addAttribute("categories",marketService.listCategories());
        model.addAttribute("product",new MarketProduct());
        return "profile/post";
    }

    @GetMapping("/post/{id}")
    public String post(Model model, @AuthenticationPrincipal MarketUser user, @PathVariable Long id) {
        MarketProduct product = marketService.getProduct(id);

        if (product == null || !product.getUser().getIdUser()
                .equals(user.getIdUser())) return "redirect:/profile/post";

        model.addAttribute("sellerUsername",user.getUsername());
        model.addAttribute("sellerEmail",user.getEmail());
        model.addAttribute("categories",marketService.listCategories());
        model.addAttribute("product",product);
        return "profile/post";
    }

    /// POSTs
    @PostMapping("/update")
    public String update(@AuthenticationPrincipal MarketUser user, @RequestParam String username,
            @RequestParam String address) {
        userService.update(user,username,address);
        return "redirect:/profile/me";
    }

    @PostMapping("/post")
    public String post(Model model, @Valid @ModelAttribute("product") MarketProduct product, BindingResult result,
            @AuthenticationPrincipal MarketUser user, @RequestParam Integer idCategory,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            model.addAttribute("categories", marketService
                    .listCategories());
            return "profile/post";
        }

        try {
            MarketCategory category = marketService.getCategory(idCategory);
            product.initProduct(user, category);
            marketService.registerProduct(product);
            return "redirect:/";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("msg", e.getMessage());
            return "redirect:/profile/post";
        }
    }

    @PostMapping("/delete")
    public String delete(@AuthenticationPrincipal MarketUser user, @RequestParam Long idProduct,
            RedirectAttributes redirectAttributes) {

        try {marketService.deleteProduct(idProduct, user);}
        catch (IllegalArgumentException e) {redirectAttributes
                .addFlashAttribute("msg", e.getMessage());}
        return "redirect:/profile/buy&sell?tab=sales";
    }
}
