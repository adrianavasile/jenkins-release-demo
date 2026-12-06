package com.demo.jenkins.service;

import com.demo.jenkins.model.Product;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductService {

    private final List<Product> products = List.of(
            new Product(1L, "Laptop", new BigDecimal("4999.99")),
            new Product(2L, "Monitor", new BigDecimal("1299.99")),
            new Product(3L, "Keyboard", new BigDecimal("299.99"))
    );

    public List<Product> findAll() {
        return products;
    }
}