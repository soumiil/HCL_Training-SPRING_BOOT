package com.jecrc;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    static void main() {
        ApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfiguration.class);

        OrderService order = context.getBean(OrderService.class);
        order.placeOrder();

        UserService user = context.getBean(UserService.class);
    }

}
