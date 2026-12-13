package com.jecrcfoundation;

import com.jecrcfoundation.payment.*;
import org.springframework.stereotype.Component;

//@Component
public class OrderService {
    private PaymentService paymentService;

    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
        System.out.println("Order service object created!");
    }

    public void placeOrder() {
        paymentService.pay();
        System.out.println("Order placed!");
    }

//    public void setPaymentService(PaymentService paymentService) {
//        this.paymentService = paymentService;
//    }
}
