package com.jecrcfoundation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class OrderService {
//    @Autowired
    private PaymentService paymentService;

    public OrderService(@Lazy PaymentService paymentService) {
        this.paymentService = paymentService;
    }

//    public OrderService() {
//        System.out.println("Eager Order Service created");
//    }

    public void placeOrder() {
        System.out.println("Circular dependency resolved");
        System.out.println("Order placed!");
        paymentService.pay();
    }

    public void getOrderDetails() {
        System.out.println("Order details...");
    }
}
