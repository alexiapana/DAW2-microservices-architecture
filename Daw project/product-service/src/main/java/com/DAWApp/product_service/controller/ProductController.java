package com.DAWApp.product_service.controller;

import com.DAWApp.product_service.model.Product;
import com.DAWApp.product_service.repository.ProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository repository;

    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    // GET toate produsele
    @GetMapping
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // GET produs dupa ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST creare produs
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return repository.save(product);
    }
}
