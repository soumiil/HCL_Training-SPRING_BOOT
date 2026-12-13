package com.jecrc.springboottest3;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PaymentGateway {
//    @Value("${PaymentGateway.type:RazorPay}")
//    private String type;
//    @Value("${PaymentGateway.retry-count:5}")
//    private int retryCount;

//    public PaymentGateway(@Value("${PaymentGateway.type}") String type,
//                          @Value("${PaymentGateway.retry-count}") int retryCount) {
//        this.type = type;
//        this.retryCount = retryCount;
//    }

    private PaymentProperty paymentProperty;

    public PaymentGateway(PaymentProperty paymentProperty) {
        this.paymentProperty = paymentProperty;
    }

//    public String getType() {
//        return type;
//    }
//
//    public void setType(String type) {
//        this.type = type;
//    }
//
//    public int getRetryCount() {
//        return retryCount;
//    }
//
//    public void setRetryCount(int retryCount) {
//        this.retryCount = retryCount;
//    }

    public PaymentProperty getPaymentProperty() {
        return this.paymentProperty;
    }

    public void print() {
        System.out.println("Payment Type: " + this.getPaymentProperty().getType());
        System.out.println("Retry Count: " + this.getPaymentProperty().getRetryCount());
        System.out.println("Enabled: " + this.getPaymentProperty().isEnabled());
        System.out.println("Timeout: " + this.getPaymentProperty().getTimeout());
    }
}
