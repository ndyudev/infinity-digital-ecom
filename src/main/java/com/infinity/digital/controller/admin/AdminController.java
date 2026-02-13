package com.infinity.digital.controller.admin;

import java.util.List;

import com.infinity.digital.model.Order;
import com.infinity.digital.service.AccountService;
import com.infinity.digital.service.OrderService;
import com.infinity.digital.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.multipart.MultipartFile;
import com.infinity.digital.service.CloudinaryService;

import jakarta.servlet.http.HttpSession;
import com.infinity.digital.model.Account;
import com.infinity.digital.repository.AccountRepository;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private AccountService accountService;

    @Autowired
    private ProductService productService;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private CloudinaryService cloudinaryService;

    @GetMapping("")
    public String dashboard(Model model) {
        List<Order> orders = orderService.findAll();
        double totalRevenue = orders.stream()
                .flatMap(o -> o.getOrderDetails().stream())
                .mapToDouble(d -> d.getPrice() * d.getQuantity())
                .sum();

        model.addAttribute("totalOrders", orders.size());
        model.addAttribute("totalRevenue", totalRevenue);
        model.addAttribute("totalUsers", accountService.findAll().size());
        model.addAttribute("totalProducts", productService.findAll().size());

        // Lấy 5 đơn gần nhất (dùng List đảo lại do chưa dùng Pageable trong ví dụ này
        // cho nhanh)
        List<Order> recentOrders = orders;
        if (orders.size() > 5) {
            recentOrders = orders.subList(orders.size() - 5, orders.size());
        }
        model.addAttribute("recentOrders", recentOrders);

        model.addAttribute("activePage", "dashboard");
        model.addAttribute("pageTitle", "Tổng quan");
        return "pages/admin/dashboard";
    }

    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        Account user = (Account) session.getAttribute("user");
        if (user == null || user.getAdmin() == null || !user.getAdmin()) {
            return "redirect:/signin";
        }
        Account account = accountRepository.findById(user.getUserName()).orElse(null);
        model.addAttribute("account", account);
        model.addAttribute("activePage", "profile");
        model.addAttribute("pageTitle", "Hồ sơ của tôi");
        return "pages/admin/profile";
    }

    @PostMapping("/profile/update")
    public String updateProfile(
            @RequestParam("fullName") String fullName,
            @RequestParam(value = "photo", required = false) MultipartFile photo,
            HttpSession session,
            RedirectAttributes redirectAttributes) {
        Account user = (Account) session.getAttribute("user");
        if (user == null || user.getAdmin() == null || !user.getAdmin()) {
            return "redirect:/signin";
        }

        Account account = accountRepository.findById(user.getUserName()).orElse(null);
        if (account != null) {
            account.setFullName(fullName);
            try {
                if (photo != null && !photo.isEmpty()) {
                    String photoUrl = cloudinaryService.uploadFile(photo);
                    account.setPhoto(photoUrl);
                }
            } catch (Exception e) {
                redirectAttributes.addFlashAttribute("errorMsg", "Lỗi tải ảnh lên: " + e.getMessage());
                return "redirect:/admin/profile";
            }
            accountRepository.save(account);
            session.setAttribute("user", account); // Update session
            redirectAttributes.addFlashAttribute("successMsg", "Cập nhật thông tin thành công!");
        }
        return "redirect:/admin/profile";
    }

    @PostMapping("/profile/password")
    public String changePassword(
            @RequestParam("oldPassword") String oldPassword,
            @RequestParam("newPassword") String newPassword,
            HttpSession session,
            RedirectAttributes redirectAttributes) {
        Account user = (Account) session.getAttribute("user");
        if (user == null || user.getAdmin() == null || !user.getAdmin()) {
            return "redirect:/signin";
        }

        Account account = accountRepository.findById(user.getUserName()).orElse(null);
        if (account != null) {
            if (!account.getPassword().equals(oldPassword)) {
                redirectAttributes.addFlashAttribute("errorMsg", "Mật khẩu cũ không chính xác!");
                return "redirect:/admin/profile";
            }
            account.setPassword(newPassword);
            accountRepository.save(account);
            session.setAttribute("user", account); // Update session
            redirectAttributes.addFlashAttribute("successMsg", "Đổi mật khẩu thành công!");
        }
        return "redirect:/admin/profile";
    }
}
