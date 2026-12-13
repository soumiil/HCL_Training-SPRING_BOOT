package com.jecrc.ordermanagementsystem;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderService {

    private final Menu menu;

    public OrderService(Menu menu) {
        this.menu = menu;
    }

    public void placeOrder(String customerName, List<Integer> selections) {

        double total = 0;

        System.out.println("\nORDER RECEIPT");
        System.out.println("Customer: " + customerName);
        System.out.println("Selected Items:");

        for (int selection : selections) {
            OrderItem item = menu.getOrderItems().get(selection - 1);
            System.out.println(item.name() + " - Rs. " + item.price());
            total += item.price();
        }

        System.out.println("Total Bill: Rs. " + total);
        System.out.println("Order placed successfully!");
    }
}
