package com.jecrcfoundation.payment;

public class UpiPaymentService implements PaymentService {
    @Override
    public void pay() {
        System.out.println("Paid from UPI");
    }
}
