package com.example.springboot_actuator.controller;

import com.example.springboot_actuator.entity.Product;
import com.example.springboot_actuator.repository.ProductRepository;
import com.example.springboot_actuator.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private ProductRepository productRepository;

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @PostMapping("/{id}/buy")
    public String buyProduct(@PathVariable Long id){
        try {
            productService.buyProduct(id);
            return "Pembelian berhasil! Stok berkurang.";
        } catch (RuntimeException e) {
            return "Gagal membeli: " + e.getMessage();
        }
    }
}
