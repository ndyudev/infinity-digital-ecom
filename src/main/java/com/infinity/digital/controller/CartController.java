package com.infinity.digital.controller;

import com.infinity.digital.model.CartItem;
import com.infinity.digital.model.Product;
import com.infinity.digital.service.CartService;
import com.infinity.digital.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private ProductService productService;

    @PostMapping("/add")
    public String addCart(@RequestParam("productId") Long productId,
            @RequestParam(value = "quantity", defaultValue = "1") Integer quantity,
            RedirectAttributes redirectAttributes) {
        Product product = productService.findById(productId);
        if (product != null) {
            if (product.getQuantity() == null || product.getQuantity() < quantity) {
                redirectAttributes.addFlashAttribute("error",
                        "Sản phẩm " + product.getName() + " không đủ số lượng trong kho!");
                return "redirect:/products";
            }

            CartItem item = new CartItem();
            item.setProductId(product.getId());
            item.setName(product.getName());
            item.setPrice(product.getPrice());
            item.setImage(product.getImage());
            item.setQuantity(quantity);
            item.setAmount(quantity * product.getPrice());
            cartService.add(item);

            redirectAttributes.addFlashAttribute("success", "Đã thêm " + product.getName() + " vào giỏ hàng.");
        } else {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy sản phẩm!");
        }
        return "redirect:/cart";
    }

    @GetMapping("/remove/{id}")
    public String removeCart(@PathVariable("id") Long id) {
        cartService.remove(id);
        return "redirect:/cart";
    }

    @PostMapping("/update/{id}")
    public String updateCart(@PathVariable("id") Long id, @RequestParam("quantity") Integer quantity,
            RedirectAttributes redirectAttributes) {
        Product product = productService.findById(id);
        if (product != null && product.getQuantity() != null && product.getQuantity() < quantity) {
            redirectAttributes.addFlashAttribute("error",
                    "Sản phẩm " + product.getName() + " chỉ còn " + product.getQuantity() + " sản phẩm!");
            return "redirect:/cart";
        }

        cartService.update(id, quantity);
        redirectAttributes.addFlashAttribute("success", "Cập nhật giỏ hàng thành công!");
        return "redirect:/cart";
    }

    @GetMapping("/clear")
    public String clearCart() {
        cartService.clear();
        return "redirect:/cart";
    }
}
