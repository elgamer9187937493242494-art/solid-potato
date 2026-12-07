package com.project.nova_market.controladores;

import com.project.nova_market.entidades.usuario.MarketUser;
import com.project.nova_market.servicios.RoleService;
import com.project.nova_market.servicios.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UsersController {
    /// Inicialización
    private final UserService userService;
    private final RoleService roleService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final SecurityContextRepository securityContext;

    public UsersController(UserService userService, RoleService roleService,
    PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager,
    SecurityContextRepository securityContext) {
        this.userService = userService;
        this.roleService = roleService;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.securityContext = securityContext;
    }

    /// GETs
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("user",new MarketUser());
        return "register";
    }

    /// POSTs
    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("user")MarketUser user, BindingResult result,
            HttpServletRequest request, HttpServletResponse response) {
        comprobateRegister(user,result);
        if (result.hasErrors()) return "register";
        String password = user.getPassword();
        user.initUser(passwordEncoder,roleService.getByName("CLIENT"));
        userService.register(user);
        loadSession(user,password,request,response);
        return "redirect:/";
    }

    /// Métodos
    private void loadSession(MarketUser user, String password,
            HttpServletRequest request, HttpServletResponse response) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(user.getUsername(),
                        password));

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authentication);

        SecurityContextHolder.setContext(context);
        securityContext.saveContext(context, request, response);
    }

    private void comprobateRegister(MarketUser user, BindingResult result) {
        if (userService.existsByEmail(user.getEmail())) {
            result.rejectValue("email", "duplicate",
                    "Este correo electrónico ya está registrado");
        }

        if (userService.existsByUsername(user.getUsername())) {
            result.rejectValue("username", "duplicate",
                    "Este nombre de usuario ya está en uso");
        }
    }
}
