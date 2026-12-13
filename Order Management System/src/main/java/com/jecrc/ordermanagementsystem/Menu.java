package com.jecrc.ordermanagementsystem;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Menu {

    private final List<OrderItem> orderItems;

    public Menu(List<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }

    public List<OrderItem> getOrderItems() {
        return orderItems;
    }

    public void displayMenu() {

        System.out.println("\nRESTAURANT MENU");

        for (int i = 0; i < orderItems.size(); i++) {
            OrderItem item = orderItems.get(i);
            System.out.println((i + 1) + ". " + item.name() + " - Rs. " + item.price());
        }
    }

}
