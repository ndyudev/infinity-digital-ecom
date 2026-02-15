package com.infinity.digital.controller;

import com.infinity.digital.model.Category;
import com.infinity.digital.service.CartService;
import com.infinity.digital.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

import com.infinity.digital.model.Account;
import com.infinity.digital.repository.AccountRepository;
import java.security.Principal;

@ControllerAdvice
public class GlobalControllerAdvice {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private CartService cartService;

    @ModelAttribute("globalCategories")
    public List<Category> getGlobalCategories() {
        return categoryService.findAll();
    }

    @ModelAttribute("cartCount")
    public int getCartCount() {
        return cartService.getCount();
    }

    @ModelAttribute("currentUser")
    public Account getCurrentUser(Principal principal) {
        if (principal != null) {
            String username = principal.getName();
            return accountRepository.findById(username).orElse(null);
        }
        return null;
    }
}
