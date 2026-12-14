package com.neha.corejava;

class Payment {
    void pay() {
        System.out.println("Processing payment");
    }
}

class CardPayment extends Payment {
    @Override
    void pay() {
        System.out.println("Paying by card");
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        Payment payment = new CardPayment();
        payment.pay();
    }
}
