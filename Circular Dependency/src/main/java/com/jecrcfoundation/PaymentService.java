package com.jecrcfoundation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class PaymentService {
//    @Autowired
    private OrderService orderService;

    public PaymentService(OrderService orderService) {
        this.orderService = orderService;
    }

//    public PaymentService() {
//        System.out.println("Eager Payment service created");
//        orderService.placeOrder();
//    }

    public void pay() {
        System.out.println("Payment done!");
        orderService.getOrderDetails();
    }
}
