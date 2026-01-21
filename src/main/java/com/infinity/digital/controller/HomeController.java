package com.infinity.digital.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    // --- USER ROUTES (English / canonical) ---
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("pageTitle", "Quantum Marketplace");
        return "pages/user/index";
    }

    @GetMapping("/cart")
    public String cart(Model model) {
        model.addAttribute("pageTitle", "Cart");
        return "pages/user/cart";
    }

    @GetMapping("/products")
    public String productList(Model model) {
        model.addAttribute("pageTitle", "Products");
        return "pages/user/products";
    }

    @GetMapping("/signin")
    public String signin() {
        return "pages/user/login";
    }

    @PostMapping("/signin")
    public String doSignin(@RequestParam(required = false) String email, Model model) {
        // Demo (chưa cần DB/auth). Chỉ để form submit không lỗi.
        model.addAttribute("loginMessage", "Sign in (demo) successful for: " + (email != null ? email : ""));
        return "pages/user/login";
    }

    @GetMapping("/signup")
    public String signup() {
        return "pages/user/register";
    }

    @PostMapping("/signup")
    public String doSignup(
            @RequestParam(required = false) String email,
            @RequestParam(required = false, name = "firstName") String firstName,
            @RequestParam(required = false, name = "lastName") String lastName,
            Model model
    ) {
        // Demo (chưa cần DB). Chỉ để form submit không lỗi.
        String fullName = ((firstName != null ? firstName : "") + " " + (lastName != null ? lastName : "")).trim();
        model.addAttribute("registerMessage", "Sign up (demo) successful" + (fullName.isEmpty() ? "" : ": " + fullName)
                + (email != null && !email.isBlank() ? " (" + email + ")" : ""));
        return "pages/user/register";
    }

    @GetMapping("/categories/{name}")
    public String category(@PathVariable String name, Model model) {
        model.addAttribute("categoryName", name.toUpperCase());
        model.addAttribute("message", "Category: " + name);
        return "pages/user/index";
    }

    @GetMapping("/products/{slug}")
    public String productDetail(@PathVariable String slug, Model model) {
        // Demo data (chưa cần DB)
        model.addAttribute("pageTitle", "Product detail");
        model.addAttribute("productSlug", slug);
        model.addAttribute("productName", slug.replace('-', ' ').toUpperCase());
        return "pages/user/product-detail";
    }
}
