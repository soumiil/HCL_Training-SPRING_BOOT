package com.jecrcfoundation;

import com.jecrcfoundation.payment.CardPayment;
import com.jecrcfoundation.payment.PaymentService;
import com.jecrcuniversity.CartService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan("com.jecrcfoundation")
public class AppConfig {

    @Bean
    public User userBean() {
        return new User("John Doe", 0);
    }

    @Bean
    public CartService cartServiceBean() {
        return new CartService();
    }

    @Bean
    @Primary
    public PaymentService createPayment() {
        return new CardPayment();
    }

    @Bean
    public OrderService createOrderService(PaymentService service) {
        PaymentService payment = createPayment();
        OrderService order = new OrderService();
        order.setPaymentService(payment);
        return order;
    }
}
