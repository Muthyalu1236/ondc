package com.ondc.gateway.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/seller")
public class GatewayController {

    @GetMapping("/health")
    public String health(){
        return "Seller up and running.";
    }
}
