package com.neha.corejava;

interface Notification {
    void send(String message);
}

class EmailNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Email sent: " + message);
    }
}

public class Interfaces {
    public static void main(String[] args) {
        Notification notification = new EmailNotification();
        notification.send("Order confirmed");
    }
}
