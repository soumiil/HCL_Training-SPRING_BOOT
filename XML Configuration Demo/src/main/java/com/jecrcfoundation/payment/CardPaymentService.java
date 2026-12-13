package com.jecrcfoundation.payment;

public class CardPaymentService implements PaymentService {
    @Override
    public void pay() {
        System.out.println("Paid from Card");
    }
}
