package com.example.demo.controller;

import com.example.demo.entity.Product;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping("/")
    public String home(Model model,
                       @RequestParam(required = false) String sort) {
        List<Product> products;

        if ("price".equals(sort)) {
            products = service.getAllSortedByPrice();
        } else {
            products = service.getAll();
        }

        model.addAttribute("products", products);
        model.addAttribute("count", products.size());
        return "index";
    }

    @PostMapping("/add")
    public String add(Product product) {
        service.save(product);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("product", service.getById(id));
        return "edit";
    }

    @PostMapping("/update")
    public String update(Product product) {
        service.save(product);
        return "redirect:/";
    }

    @GetMapping("/search")
    public String search(@RequestParam String keyword, Model model) {
        if (keyword == null || keyword.trim().isEmpty()) {
            model.addAttribute("error", "Input cannot be empty");
            model.addAttribute("products", service.getAll());
        } else {
            List<Product> results = service.searchByName(keyword);
            model.addAttribute("products", results);
            model.addAttribute("count", results.size());
        }
        return "index";
    }
}
