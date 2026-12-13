package com.jecrcfoundation;

import com.jecrcfoundation.sample.A;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main() {
        ApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfiguration.class);

        OrderService orderService = context.getBean(OrderService.class);
        orderService.placeOrder();

        // circular dependency problem: A needs B to instantiate, and B needs A
//        A a = new A(new B(new A(new B())));

//        A a = context.getBean(A.class);
    }
}
