package com.jecrc.payment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("upiPayment")
@Qualifier
public class UpiPayment implements PaymentService {
    @Override
    public void pay() {
        System.out.println("Paid by UPI...");
    }
}
