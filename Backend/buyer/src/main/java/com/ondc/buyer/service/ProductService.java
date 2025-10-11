package com.ondc.buyer.service;

import com.ondc.buyer.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private WebClient webClient;

    public List<String> getSellerProducts(){
        return webClient.get()
                .uri("http://localhost:8080/seller/products")
                .retrieve()
                .bodyToFlux(String.class)
                .collectList()
                .block();
    }

}
