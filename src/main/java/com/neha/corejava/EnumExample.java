package com.neha.corejava;

enum OrderStatus {
    PLACED, SHIPPED, DELIVERED, CANCELLED
}

public class EnumExample {
    public static void main(String[] args) {
        OrderStatus status = OrderStatus.SHIPPED;
        System.out.println("Current order status: " + status);
    }
}
