package com.jecrcfoundation;

import com.jecrcfoundation.payment.CardPayment;
import com.jecrcfoundation.payment.PaymentService;
import com.jecrcfoundation.payment.UpiPayment;
import com.jecrcuniversity.CartService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main(String[] args) {
//        System.out.println("Hello world");

        // Mannual Dependency Injection
//        app.PaymentService paymentService = new app.PaymentService();
//        app.OrderService order = new app.OrderService(paymentService);
//        order.placeOrder();

        // Inversion of Control - IOC Container manage beans
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        OrderService order = context.getBean(OrderService.class);
        order.placeOrder();

        User user = context.getBean(User.class);
        System.out.println(user.getName() + " " + user.getAge());

        CartService cartService = context.getBean(CartService.class);
        cartService.addToCart();
    }
}
