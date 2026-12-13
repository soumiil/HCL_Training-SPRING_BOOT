package com.jecrcfoundation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    static void main() {
//        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        // 1. Get beans by type
//        OrderService orderService = context.getBean(OrderService.class);
//        orderService.placeOrder();

        //2. Get bean by id
//        OrderService orderService2 = context.getBean("orderService", OrderService.class);
//        orderService2.placeOrder();
//
//        PaymentService paymentService = context.getBean(PaymentService.class);
//        paymentService.pay();

        // 3. Call by name attribute
//        OrderService orderService = context.getBean("orderServiceBean1", OrderService.class);
//        orderService.placeOrder();

        // 4. Dependency injection by xml
//        OrderService orderService = context.getBean("orderService", OrderService.class);
//        orderService.placeOrder();

        // Access of UserService bean
        UserService userService = context.getBean(UserService.class);
        System.out.println(
                "Username: " + userService.getUsername()
        );
    }
}
