package com.jecrc.springboottest3;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class JecrcApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(JecrcApplication.class, args);

//        PaymentGateway paymentGateway = context.getBean(PaymentGateway.class);

        // 1. Set values using bean object
//        paymentGateway.setType("PAYTM");
//        paymentGateway.setRetryCount(5);

        // 2. Get values using bean object
//        System.out.println("Payment Type: " + paymentGateway.getPaymentProperty().getType());
//        System.out.println("Retry Count: " + paymentGateway.getPaymentProperty().getRetryCount());
//        System.out.println("Enbled: " + paymentGateway.getPaymentProperty().isEnabled());
//        System.out.println("Timeout: " + paymentGateway.getPaymentProperty().getTimeout());

//        paymentGateway.print();

    }

}
