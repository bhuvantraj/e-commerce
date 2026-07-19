package com.example.ecommerce.controller;

import com.example.ecommerce.dto.ProductDto;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.service.ProductService;

import jakarta.validation.Valid;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(
            ProductService productService) {

        this.productService = productService;
    }

    @GetMapping
    public List<Product> getProducts(
            Authentication authentication) {

        return productService
                .getAllProducts(authentication);
    }

    @PostMapping
    public Product createProduct(
            @Valid @RequestBody ProductDto dto,
            Authentication authentication) {

        return productService
                .createProduct(dto, authentication);
    }

    @PutMapping("/{id}")
    public Product updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductDto dto,
            Authentication authentication) {

        return productService
                .updateProduct(id, dto, authentication);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(
            @PathVariable Long id,
            Authentication authentication) {

        productService.deleteProduct(id, authentication);
    }
}