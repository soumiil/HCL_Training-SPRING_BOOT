package com.jecrc.ordermanagementsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class OrderManagementSystemApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(OrderManagementSystemApplication.class, args);

        Menu menu = context.getBean(Menu.class);
        menu.displayMenu();

        OrderService orderService = context.getBean(OrderService.class);
        orderService.placeOrder("Soumil Agarwal", List.of(1,2,3));
    }

    @Bean
    public OrderItem getPizzaBean() {
        return new OrderItem("Pizza", 200.0);
    }

    @Bean
    public OrderItem getBurgerBean() {
        return new OrderItem("Burger", 150.0);
    }

    @Bean
    public OrderItem getCoffeeBean() {
        return new OrderItem("Coffee", 120.0);
    }

}
