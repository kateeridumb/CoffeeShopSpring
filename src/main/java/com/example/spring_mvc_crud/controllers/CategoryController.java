package com.example.spring_mvc_crud.controllers;

import com.example.spring_mvc_crud.models.Category;
import com.example.spring_mvc_crud.services.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("categories", service.getAll());
        return "categories";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("category", new Category());
        return "category-form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Category c = service.getById(id);
        if (c == null) return "redirect:/categories";
        model.addAttribute("category", c);
        return "category-form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Category category, BindingResult br) {
        if (br.hasErrors()) return "category-form";
        service.save(category);
        return "redirect:/categories";
    }

    @PostMapping("/delete-logical")
    public String deleteLogical(@RequestParam(required = false) Long[] ids) {
        if (ids != null) service.deleteLogical(java.util.Arrays.asList(ids));
        return "redirect:/categories";
    }

    @PostMapping("/delete-physical")
    public String deletePhysical(@RequestParam(required = false) Long[] ids) {
        if (ids != null) service.deletePhysical(java.util.Arrays.asList(ids));
        return "redirect:/categories";
    }

    @GetMapping("/delete-logical/{id}")
    public String deleteLogicalOne(@PathVariable Long id) {
        service.deleteLogical(java.util.List.of(id));
        return "redirect:/categories";
    }

    @GetMapping("/delete-physical/{id}")
    public String deletePhysicalOne(@PathVariable Long id) {
        service.deletePhysical(java.util.List.of(id));
        return "redirect:/categories";
    }
}
