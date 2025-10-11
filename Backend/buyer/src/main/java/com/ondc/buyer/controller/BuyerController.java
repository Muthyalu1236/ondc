package com.ondc.buyer.controller;

import com.ondc.buyer.model.Product;
import com.ondc.buyer.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/buyer")
public class BuyerController {

    @Autowired
    private ProductService service;

    @GetMapping("/health")
    public String health(){
        return "buyer here up and running.";
    }

    @GetMapping("/products")
    public List<String> getAllProducts(){
        return service.getSellerProducts();
    }

}
