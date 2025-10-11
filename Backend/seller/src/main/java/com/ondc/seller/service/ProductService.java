package com.ondc.seller.service;

import com.ondc.seller.model.Product;
import com.ondc.seller.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repo){
        this.repository=repo;
    }

    public Product addProduct(Product product) {
        repository.save(product);
        return product;
    }

    public List<Product> getProducts() {
        return repository.findAll();
    }


    public Optional<Product> getProduct(Long id) {
        return repository.findById(id);
    }
}
