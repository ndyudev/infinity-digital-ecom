package com.infinity.digital.controller.admin;

import com.infinity.digital.model.Category;
import com.infinity.digital.model.Product;
import com.infinity.digital.service.CategoryService;
import com.infinity.digital.service.CloudinaryService;
import com.infinity.digital.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.validation.BindingResult;
import jakarta.validation.Valid;
import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/admin/products")
public class ProductManagementController {

    @Autowired
    ProductService productService;

    @Autowired
    CategoryService categoryService;

    @Autowired
    CloudinaryService cloudinaryService;

    // Remove the static @ModelAttribute("products") that fetches all records

    @ModelAttribute("categories")
    public List<Category> listCategory() {
        return categoryService.findAll();
    }

    @ModelAttribute
    public void commonAttributes(Model model) {
        model.addAttribute("activePage", "products");
        model.addAttribute("pageTitle", "Quản lý sản phẩm");
    }

    @GetMapping("")
    public String index(Model model,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        if (!model.containsAttribute("form")) {
            model.addAttribute("form", new Product());
        }

        // Paginate and sort by id descending
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        Page<Product> productPage = productService.findAll(pageable);

        model.addAttribute("productPage", productPage);
        return "pages/admin/products";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("form") Product product, BindingResult result,
            @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model,
            RedirectAttributes params) {

        if (result.hasErrors()) {
            model.addAttribute("message", "Vui lòng kiểm tra lại dữ liệu nhập!");
            model.addAttribute("messageType", "error");
            Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
            model.addAttribute("productPage", productService.findAll(pageable));
            return "pages/admin/products";
        }

        try {
            if (imageFile != null && !imageFile.isEmpty()) {
                String imageUrl = cloudinaryService.uploadFile(imageFile);
                product.setImage(imageUrl);
            }
            productService.save(product);
            params.addFlashAttribute("message", "Thêm mới thành công!");
        } catch (IOException e) {
            params.addFlashAttribute("message", "Lỗi upload ảnh: " + e.getMessage());
        }

        return "redirect:/admin/products";
    }

    @PostMapping("/update")
    public String update(@Valid @ModelAttribute("form") Product product, BindingResult result,
            @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model,
            RedirectAttributes params) {

        if (result.hasErrors()) {
            model.addAttribute("message", "Vui lòng kiểm tra lại dữ liệu nhập!");
            model.addAttribute("messageType", "error");
            Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
            model.addAttribute("productPage", productService.findAll(pageable));
            return "pages/admin/products";
        }
        try {
            if (imageFile != null && !imageFile.isEmpty()) {
                // Có thể xử lý xóa ảnh cũ trước khi upload ảnh mới tại đây nếu lưu publicId
                String imageUrl = cloudinaryService.uploadFile(imageFile);
                product.setImage(imageUrl);
            } else {
                // Giữ nguyên ảnh cũ nếu không chọn ảnh mới
                Product existingProduct = productService.findById(product.getId());
                if (existingProduct != null) {
                    product.setImage(existingProduct.getImage());
                }
            }
            productService.save(product);
            params.addFlashAttribute("message", "Cập nhật thành công!");
        } catch (IOException e) {
            params.addFlashAttribute("message", "Lỗi upload ảnh: " + e.getMessage());
        }

        return "redirect:/admin/products";
    }

    @PostMapping("/delete")
    public String delete(@ModelAttribute("form") Product product, RedirectAttributes params) {
        if (product.getId() != null) {
            productService.delete(product.getId());
            params.addFlashAttribute("message", "Xóa thành công!");
        }
        return "redirect:/admin/products";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id, RedirectAttributes params) {
        productService.delete(id);
        params.addFlashAttribute("message", "Xóa thành công!");
        return "redirect:/admin/products";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            RedirectAttributes params) {
        Product item = productService.findById(id);
        if (item == null) {
            params.addFlashAttribute("message", "Không tìm thấy sản phẩm!");
            return "redirect:/admin/products";
        }
        model.addAttribute("form", item);

        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        Page<Product> productPage = productService.findAll(pageable);
        model.addAttribute("productPage", productPage);

        return "pages/admin/products";
    }
}
