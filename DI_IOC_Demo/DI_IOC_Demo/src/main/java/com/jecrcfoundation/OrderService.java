package com.jecrcfoundation;

import com.jecrcfoundation.payment.PaymentService;
import com.jecrcuniversity.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.Map;

// Constructor Injection
//@Component
//public class OrderService {
//    private final PaymentService paymentService;
//
//    public OrderService(@Qualifier("upiPayment") PaymentService paymentService) {
//        this.paymentService = paymentService;
//    }
//
//    public void placeOrder() {
//        paymentService.pay();
//        System.out.println("Order Placed!");
//    }
//}

// Field Injection
//@Component
//public class OrderService {
//    @Autowired
//    private PaymentService paymentService;
//
//    public void placeOrder() {
//        paymentService.pay();
//        System.out.println("Order Placed!");
//    }
//}

// Setter Injection
//@Component
public class OrderService {
    private PaymentService paymentService;

    @Autowired
    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void placeOrder() {
        paymentService.pay();
        System.out.println("Order Placed!");
    }
}
