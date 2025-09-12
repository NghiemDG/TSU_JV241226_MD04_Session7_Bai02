package ra.md4_ss07_ex01.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ra.md4_ss07_ex01.model.entity.Category;
import ra.md4_ss07_ex01.model.service.impl.CategoryServiceImpl;

import java.util.List;

@Controller
@RequestMapping("/categories")
public class CategoryController {
    @Autowired
    CategoryServiceImpl categoryService;

    @GetMapping
    public String listCategories(Model model) {
        model.addAttribute("categories", categoryService.findAll());
        return "listCategories";
    }

    @GetMapping("/add")
    public String addCategory(Model model) {
        model.addAttribute("categories", new Category());
        return "addCategory";
    }

    @PostMapping("/add")
    public String addCategory(@ModelAttribute("category") Category category, Model model) {

        if (category.getCateName().trim().isEmpty()) {
            model.addAttribute("emptyError", true);
            return "addCategory";
        } else if (!categoryService.findByCategoryName(category.getCateName()).isEmpty()) {
            model.addAttribute("existError", true);
            return "addCategory";
        }
        categoryService.save(category);
        return "redirect:/categories";
    }

}
