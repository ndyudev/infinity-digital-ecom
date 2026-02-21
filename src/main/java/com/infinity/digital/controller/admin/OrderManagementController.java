package com.infinity.digital.controller.admin;

import com.infinity.digital.model.Order;
import com.infinity.digital.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/admin/orders")
public class OrderManagementController {

    @Autowired
    private OrderService orderService;

    @GetMapping
    public String listOrders(Model model,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createAt").descending());
        Page<Order> orderPage = orderService.findAll(pageable);

        model.addAttribute("orderPage", orderPage);
        model.addAttribute("activePage", "orders");
        model.addAttribute("pageTitle", "Quản lý đơn hàng");

        return "pages/admin/orders";
    }
}
