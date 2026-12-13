package com.jecrc.payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("cardPayment")
@Qualifier
public class CardPayement implements PaymentService{
    @Override
    public void pay() {
        System.out.println("Paid by card...");
    }
}
