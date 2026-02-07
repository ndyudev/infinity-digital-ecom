package com.infinity.digital.controller.admin;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @GetMapping("")
    public String dashboard(Model model) {
        model.addAttribute("activePage", "dashboard");
        model.addAttribute("pageTitle", "Tổng quan");
        return "pages/admin/dashboard";
    }

    @GetMapping("/products")
    public String products(Model model) {
        model.addAttribute("activePage", "products");
        model.addAttribute("pageTitle", "Quản lý sản phẩm");
        return "pages/admin/products";
    }

    @GetMapping("/users")
    public String users(Model model) {
        model.addAttribute("activePage", "users");
        model.addAttribute("pageTitle", "Quản lý người dùng");
        return "pages/admin/users";
    }

    @GetMapping("/orders")
    public String orders(Model model) {
        model.addAttribute("activePage", "orders");
        model.addAttribute("pageTitle", "Quản lý đơn hàng");
        // Demo: chưa làm DB/page riêng, tạm dùng dashboard
        return "pages/admin/dashboard";
    }

    @GetMapping("/categories")
    public String categories(Model model) {
        model.addAttribute("activePage", "categories");
        model.addAttribute("pageTitle", "Quản lý danh mục");
        return "pages/admin/categories";
    }
}
