package com.jecrc.springboottest2;

import org.springframework.stereotype.Component;

@Component
public class PaymentService {

    void pay() {
        System.out.println("Payment done...");   
    }

}
