package com.infinity.digital.controller.admin;

import com.infinity.digital.model.Account;
import com.infinity.digital.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/users")
public class AccountManagementController {

    @Autowired
    private AccountService accountService;

    @GetMapping
    public String listUsers(Model model,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Account> accountPage = accountService.findAll(pageable);

        model.addAttribute("accountPage", accountPage);
        model.addAttribute("activePage", "users");
        return "pages/admin/users";
    }

    @PostMapping("/toggle-status")
    public String toggleStatus(@RequestParam("username") String username) {
        Account account = accountService.findById(username);
        if (account != null) {
            account.setActivated(account.getActivated() != null ? !account.getActivated() : true);
            accountService.save(account);
        }
        return "redirect:/admin/users";
    }

    @PostMapping("/toggle-role")
    public String toggleRole(@RequestParam("username") String username) {
        Account account = accountService.findById(username);
        if (account != null) {
            account.setAdmin(account.getAdmin() != null ? !account.getAdmin() : true);
            accountService.save(account);
        }
        return "redirect:/admin/users";
    }

    @PostMapping("/delete")
    public String deleteUser(@RequestParam("username") String username) {
        try {
            accountService.delete(username);
        } catch (Exception e) {
            // Log error or set flash attribute
        }
        return "redirect:/admin/users";
    }
}
