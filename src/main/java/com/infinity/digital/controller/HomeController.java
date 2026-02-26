package com.infinity.digital.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.multipart.MultipartFile;
import com.infinity.digital.service.CloudinaryService;

import com.infinity.digital.model.Account;
import com.infinity.digital.model.CartItem;
import com.infinity.digital.model.Order;
import com.infinity.digital.model.OrderDetail;
import com.infinity.digital.model.Product;
import com.infinity.digital.repository.AccountRepository;
import com.infinity.digital.repository.ProductRepository;
import com.infinity.digital.service.CartService;
import com.infinity.digital.service.ProductService;
import com.infinity.digital.service.OrderService;
import jakarta.servlet.http.HttpSession;

import java.time.LocalDate;
import java.util.ArrayList;

@Controller
public class HomeController {

    @Autowired
    private ProductService productService;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private CartService cartService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private CloudinaryService cloudinaryService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("pageTitle", "Quantum Marketplace");
        return "pages/user/index";
    }

    @GetMapping("/cart")
    public String cart(Model model) {
        model.addAttribute("pageTitle", "Giỏ hàng của bạn");
        model.addAttribute("cartItems", cartService.getCartItems());
        model.addAttribute("totalAmount", cartService.getAmount());
        return "pages/user/cart";
    }

    @GetMapping("/products")
    public String productList(Model model,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) String sortMethod,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "9") int size) {

        Sort sort = Sort.by("id").descending(); // newest by default
        if ("priceAsc".equals(sortMethod)) {
            sort = Sort.by("price").ascending();
        } else if ("priceDesc".equals(sortMethod)) {
            sort = Sort.by("price").descending();
        } else if ("newest".equals(sortMethod)) {
            sort = Sort.by("id").descending();
        }

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Product> productPage = productRepository.findProductsWithFilters(keyword, category, minPrice, maxPrice,
                pageable);

        if (keyword != null && !keyword.isEmpty()) {
            model.addAttribute("keyword", keyword);
        }
        if (category != null && !category.isEmpty()) {
            model.addAttribute("category", category);
        }
        if (minPrice != null) {
            model.addAttribute("minPrice", minPrice);
        }
        if (maxPrice != null) {
            model.addAttribute("maxPrice", maxPrice);
        }

        model.addAttribute("productPage", productPage);
        model.addAttribute("pageTitle", "Sản phẩm");
        model.addAttribute("sortMethod", sortMethod);
        return "pages/user/products";
    }

    @GetMapping("/signin")
    public String signin(Model model) {
        return "pages/user/login";
    }

    @PostMapping("/signin")
    public String doSignin(@RequestParam("email") String email,
            @RequestParam("password") String password,
            HttpSession session,
            Model model) {
        Account account = accountRepository.findById(email).orElse(null);
        if (account != null && account.getPassword().equals(password)) {
            session.setAttribute("user", account);
            return "redirect:/";
        }
        model.addAttribute("loginError", "Sai tài khoản hoặc mật khẩu!");
        return "pages/user/login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.removeAttribute("user");
        return "redirect:/signin";
    }

    @GetMapping("/signup")
    public String signup() {
        return "pages/user/register";
    }

    @PostMapping("/signup")
    public String doSignup(
            @RequestParam("email") String email,
            @RequestParam("firstName") String firstName,
            @RequestParam("lastName") String lastName,
            @RequestParam("password") String password,
            Model model) {

        if (accountRepository.existsById(email)) {
            model.addAttribute("registerError", "Email này đã được sử dụng!");
            return "pages/user/register";
        }

        try {
            Account account = new Account();
            account.setUserName(email);
            account.setEmail(email);
            account.setFullName(firstName + " " + lastName);
            account.setPassword(password);
            account.setActivated(true);
            account.setAdmin(false);

            accountRepository.save(account);
            model.addAttribute("registerMessage", "Đăng ký thành công! Vui lòng đăng nhập.");
            return "pages/user/login";
        } catch (Exception e) {
            model.addAttribute("registerError", "Đã xảy ra lỗi: " + e.getMessage());
            return "pages/user/register";
        }
    }

    @GetMapping("/categories/{name}")
    public String category(@PathVariable String name, Model model) {
        model.addAttribute("categoryName", name.toUpperCase());
        model.addAttribute("message", "Category: " + name);
        return "pages/user/index";
    }

    @PostMapping("/checkout")
    public String checkout(
            @RequestParam("address") String address,
            HttpSession session,
            RedirectAttributes redirectAttributes) {
        Account user = (Account) session.getAttribute("user");
        if (user == null) {
            return "redirect:/signin";
        }

        if (cartService.getCount() == 0) {
            redirectAttributes.addFlashAttribute("error", "Giỏ hàng của bạn đang trống.");
            return "redirect:/cart";
        }

        try {
            Order order = new Order();
            order.setAccount(user);
            order.setCreateAt(LocalDate.now());
            order.setAddress(address);

            // Create Order Details
            java.util.List<OrderDetail> details = new ArrayList<>();
            for (CartItem item : cartService.getCartItems()) {
                OrderDetail detail = new OrderDetail();
                detail.setOrder(order);
                Product product = productService.findById(item.getProductId());

                // Trừ số lượng kho
                if (product.getQuantity() != null) {
                    product.setQuantity(product.getQuantity() - item.getQuantity());
                    if (product.getQuantity() <= 0) {
                        product.setQuantity(0);
                        product.setAvailable(false);
                    }
                    productService.save(product);
                }

                detail.setProduct(product);
                detail.setPrice(item.getPrice());
                detail.setQuantity(item.getQuantity());
                details.add(detail);
            }
            order.setOrderDetails(details);

            orderService.save(order);
            cartService.clear();

            redirectAttributes.addFlashAttribute("success", "Đặt hàng thành công! Mã đơn: #" + order.getId());
            return "redirect:/orders";
        } catch (Exception e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "Có lỗi xảy ra: " + e.getMessage());
            return "redirect:/cart";
        }
    }

    @GetMapping("/orders")
    public String orderHistory(HttpSession session, Model model) {
        Account user = (Account) session.getAttribute("user");
        if (user == null) {
            return "redirect:/signin";
        }

        java.util.List<Order> orders = orderService.findByUsername(user.getUserName());
        model.addAttribute("orders", orders);
        model.addAttribute("pageTitle", "Lịch sử đơn hàng");
        return "pages/user/orders";
    }

    @GetMapping("/products/{id}")
    public String productDetail(@PathVariable Long id, Model model) {
        Product product = productService.findById(id);
        if (product == null || (product.getIsActive() != null && !product.getIsActive())) {
            return "redirect:/products";
        }
        model.addAttribute("product", product);
        model.addAttribute("pageTitle", product.getName());
        return "pages/user/product-detail";
    }

    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        Account user = (Account) session.getAttribute("user");
        if (user == null) {
            return "redirect:/signin";
        }
        // Lấy thông tin mới nhất từ DB
        Account account = accountRepository.findById(user.getUserName()).orElse(null);
        model.addAttribute("account", account);
        model.addAttribute("pageTitle", "Thông tin tài khoản");
        return "pages/user/profile";
    }

    @PostMapping("/profile/update")
    public String updateProfile(
            @RequestParam("fullName") String fullName,
            @RequestParam(value = "photo", required = false) MultipartFile photo,
            HttpSession session,
            RedirectAttributes redirectAttributes) {
        Account user = (Account) session.getAttribute("user");
        if (user == null) {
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
                return "redirect:/profile";
            }
            accountRepository.save(account);
            session.setAttribute("user", account); // Update session
            redirectAttributes.addFlashAttribute("successMsg", "Cập nhật thông tin thành công!");
        }
        return "redirect:/profile";
    }

    @PostMapping("/profile/password")
    public String changePassword(
            @RequestParam("oldPassword") String oldPassword,
            @RequestParam("newPassword") String newPassword,
            HttpSession session,
            RedirectAttributes redirectAttributes) {
        Account user = (Account) session.getAttribute("user");
        if (user == null) {
            return "redirect:/signin";
        }

        Account account = accountRepository.findById(user.getUserName()).orElse(null);
        if (account != null) {
            if (!account.getPassword().equals(oldPassword)) {
                redirectAttributes.addFlashAttribute("errorMsg", "Mật khẩu cũ không chính xác!");
                return "redirect:/profile";
            }
            account.setPassword(newPassword);
            accountRepository.save(account);
            session.setAttribute("user", account); // Update session
            redirectAttributes.addFlashAttribute("successMsg", "Đổi mật khẩu thành công!");
        }
        return "redirect:/profile";
    }
}
