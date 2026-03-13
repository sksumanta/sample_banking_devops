package com.banking.gateway;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ApiGatewayController {

    RestTemplate restTemplate = new RestTemplate();

    @GetMapping("/internet-banking")
    public String internetBanking() {
        return restTemplate.getForObject(
                "http://localhost:8080/internet-banking",
                String.class);
    }

    @GetMapping("/withdraw")
    public String withdraw() {
        return restTemplate.getForObject(
                "http://localhost:8081/withdraw",
                String.class);
    }

    @GetMapping("/deposit")
    public String deposit() {
        return restTemplate.getForObject(
                "http://localhost:8082/deposit",
                String.class);
    }

    @GetMapping("/customer-care")
    public String customerCare() {
        return restTemplate.getForObject(
                "http://localhost:8083/customer-care",
                String.class);
    }

}