package com.example.ecommerce.service;

import com.example.ecommerce.dto.ProductDto;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.repository.ProductRepository;
import com.example.ecommerce.repository.UserRepository;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public ProductService(
            ProductRepository productRepository,
            UserRepository userRepository) {

        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    public List<Product> getAllProducts(Authentication authentication) {

        User user = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow();

        return productRepository.findByUser(user);
    }

    public Product createProduct(
            ProductDto dto,
            Authentication authentication) {

        User user = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow();

        Product product = new Product();

        product.setName(dto.getName());
        product.setCategory(dto.getCategory());
        product.setPrice(dto.getPrice());
        product.setUser(user);

        return productRepository.save(product);
    }

    public Product updateProduct(
            Long id,
            ProductDto dto,
            Authentication authentication) {

        User user = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow();

        Product product = productRepository.findById(id)
                .orElseThrow();

        if (!product.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Access denied");
        }

        product.setName(dto.getName());
        product.setCategory(dto.getCategory());
        product.setPrice(dto.getPrice());

        return productRepository.save(product);
    }

    public void deleteProduct(
            Long id,
            Authentication authentication) {

        User user = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow();

        Product product = productRepository.findById(id)
                .orElseThrow();

        if (!product.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Access denied");
        }

        productRepository.delete(product);
    }
}