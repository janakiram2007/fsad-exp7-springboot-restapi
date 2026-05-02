package com.example.courseapi.controller;

import com.example.courseapi.entity.Product;
import com.example.courseapi.repository.ProductRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository repo;

    public ProductController(ProductRepository repo) {
        this.repo = repo;
    }

    // Add product
    @PostMapping
    public Product addProduct(@RequestBody Product p) {
        return repo.save(p);
    }

    // Get all products
    @GetMapping
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    // Search by category
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {
        return repo.findByCategory(category);
    }

    // Filter by price
    @GetMapping("/filter")
    public List<Product> filterByPrice(@RequestParam double min,
                                       @RequestParam double max) {
        return repo.findByPriceBetween(min, max);
    }

    // Sort products
    @GetMapping("/sorted")
    public List<Product> getSortedProducts() {
        return repo.sortByPrice();
    }
}