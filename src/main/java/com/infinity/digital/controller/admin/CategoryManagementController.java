package com.infinity.digital.controller.admin;

import com.infinity.digital.model.Category;
import com.infinity.digital.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/admin/categories")
public class CategoryManagementController {
    @Autowired
    CategoryService categoryService;

    @ModelAttribute("categories")
    public List<Category> listCategory() {
        return categoryService.findAll();
    }

    @ModelAttribute
    public void commonAttributes(Model model) {
        model.addAttribute("activePage", "categories");
        model.addAttribute("pageTitle", "Quản lý danh mục");
    }

    @GetMapping("")
    public String index(Model model) {
        if (!model.containsAttribute("form")) {
            model.addAttribute("form", new Category());
        }
        return "pages/admin/categories";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute("form") Category category, RedirectAttributes params) {
        categoryService.save(category);

        params.addFlashAttribute("message", "Thêm mới thành công!");
        return "redirect:/admin/categories";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute("form") Category category, RedirectAttributes params) {
        categoryService.save(category);
        params.addFlashAttribute("message", "Cập nhật thành công!");
        return "redirect:/admin/categories";
    }

    @PostMapping("/delete")
    public String delete(@ModelAttribute("form") Category category, RedirectAttributes params) {
        if (category.getId() != null) {
            categoryService.delete(category.getId());
            params.addFlashAttribute("message", "Xóa thành công!");
        }
        return "redirect:/admin/categories";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") String id, RedirectAttributes params) {
        categoryService.delete(id);
        params.addFlashAttribute("message", "Xóa thành công!");
        return "redirect:/admin/categories";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") String id, Model model, RedirectAttributes params) {
        Category item = categoryService.findById(id);
        if (item == null) {
            params.addFlashAttribute("message", "Không tìm thấy danh mục!");
            return "redirect:/admin/categories";
        }
        model.addAttribute("form", item);

        return "pages/admin/categories";
    }
}