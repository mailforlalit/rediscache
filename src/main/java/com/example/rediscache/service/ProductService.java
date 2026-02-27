package com.example.rediscache.service;

import com.example.rediscache.entity.Product;
import com.example.rediscache.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    @Cacheable(value="products", key="#id")
    public Product getProductById(Long id){
        System.out.println("Fetch from DB");
        return productRepository.findById(id).orElseThrow(() ->
            new RuntimeException("Product not found"));
    }
}
