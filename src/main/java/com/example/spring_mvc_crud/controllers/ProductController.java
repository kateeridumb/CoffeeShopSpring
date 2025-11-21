package com.example.spring_mvc_crud.controllers;

import com.example.spring_mvc_crud.models.Product;
import com.example.spring_mvc_crud.services.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    @GetMapping
    public String list(Model model,
                       @RequestParam(required = false, defaultValue = "") String q,
                       @RequestParam(required = false, defaultValue = "") String sort) {
        model.addAttribute("products", service.searchAndSort(q, sort));
        return "products";
    }

    @GetMapping("/create")
    public String form(Model model) {
        model.addAttribute("product", new Product());
        return "product-form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Product p = service.getById(id);
        if (p == null) {
            return "redirect:/products";
        }
        model.addAttribute("product", p);
        return "product-form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute Product product, BindingResult br) {
        if (br.hasErrors()) return "product-form";
        service.save(product);
        return "redirect:/products";
    }

    @PostMapping("/delete-logical")
    public String logical(@RequestParam(required = false) Long[] ids) {
        if (ids != null) service.deleteLogical(java.util.Arrays.asList(ids));
        return "redirect:/products";
    }

    @PostMapping("/delete-physical")
    public String physical(@RequestParam(required = false) Long[] ids) {
        if (ids != null) service.deletePhysical(java.util.Arrays.asList(ids));
        return "redirect:/products";
    }

    @GetMapping("/delete-logical/{id}")
    public String deleteLogicalOne(@PathVariable Long id) {
        service.deleteLogicalOne(id);
        return "redirect:/products";
    }

    @GetMapping("/delete-physical/{id}")
    public String deletePhysicalOne(@PathVariable Long id) {
        service.deletePhysicalOne(id);
        return "redirect:/products";
    }
}
