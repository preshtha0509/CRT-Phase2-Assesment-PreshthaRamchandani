// Circuit Breaker prevents repeated calls to a failing service.
// It is needed to avoid cascading failures and improve fault tolerance.

package com.example.demo.q13;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PaymentService {

    @Autowired
    private RestTemplate restTemplate;

    @CircuitBreaker(name = "paymentService", fallbackMethod = "fallback")
    public PaymentResponse getPayment() {

        return restTemplate.getForObject(
                "http://payment-service/pay",
                PaymentResponse.class
        );
    }

    public PaymentResponse fallback(Exception ex) {

        return new PaymentResponse();
    }
}