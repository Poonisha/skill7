package com.klu.service;

import com.klu.model.Product;
import com.klu.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    // Constructor Injection
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // ===============================
    // 1️⃣ CREATE
    // ===============================
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    // ===============================
    // 2️⃣ READ ALL
    // ===============================
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // ===============================
    // 3️⃣ READ BY ID
    // ===============================
    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    // ===============================
    // 4️⃣ UPDATE
    // ===============================
    public Product updateProduct(Long id, Product product) {

        Product existing = productRepository.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(product.getName());
            existing.setPrice(product.getPrice());
            existing.setQuantity(product.getQuantity());
            existing.setImageUrl(product.getImageUrl());

            return productRepository.save(existing);
        }

        return null;
    }

    // ===============================
    // 5️⃣ DELETE
    // ===============================
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}