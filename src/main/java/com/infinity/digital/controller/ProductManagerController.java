package com.infinity.digital.controller;

import com.infinity.digital.service.Impl.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/product")
public class ProductManagerController {

    @Autowired
    ProductServiceImpl productService;
    @GetMapping("")
    public String index(Model product) {
        product.addAttribute("productsList", productService.findAll());
        return "pages/user/products";
    }
}
