package com.example.demo_api.service;

import com.example.demo_api.entity.Product;
import com.example.demo_api.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }   

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    public Product updateProduct(Long id, Product updatedProduct) {
        Optional<Product> existingProductOpt = productRepository.findById(id);
        if (existingProductOpt.isPresent()) {
            Product product = existingProductOpt.get();
            product.setName(updatedProduct.getName());
            product.setPrice(updatedProduct.getPrice());
            product.setQuantity(updatedProduct.getQuantity());
            return productRepository.save(product);
        } else {
            throw new RuntimeException("Product not found with id " + id);
        }
        // return productRepository.findById(id)
        //         .map(product -> {
        //             product.setName(updatedProduct.getName());
        //             product.setPrice(updatedProduct.getPrice());
        //             product.setQuantity(updatedProduct.getQuantity());
        //             return productRepository.save(product);
        //         })
        //         .orElseThrow(() -> new RuntimeException("Product not found with id " + id));
    }   

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

}
