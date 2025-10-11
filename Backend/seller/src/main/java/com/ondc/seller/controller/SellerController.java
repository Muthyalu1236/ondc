package com.ondc.seller.controller;

import com.ondc.seller.model.Product;
import com.ondc.seller.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/seller")
public class SellerController {

    @Autowired
    private ProductService service;

    @GetMapping("/health")
    public String health(){
        return "Seller up and running.";
    }

    @GetMapping("/products")
    public List<String> prods(){
        return List.of("mobile", "laptop", "ipad");
    }

    @PostMapping("/add")
    public Product addProduct(@RequestBody Product product){
        return service.addProduct(product);
    }

    @GetMapping("/getAll")
    public List<Product> getProducts(){
        return service.getProducts();
    }

    @GetMapping("get/{id}")
    public Optional<Product> getProduct(@PathVariable Long id){
        return service.getProduct(id);
    }



}
