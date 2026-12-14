package com.neha.corejava;

public class TypeCasting {
    public static void main(String[] args) {
        int number = 100;
        double widened = number; // Widening: automatic

        double price = 99.75;
        int narrowed = (int) price; // Narrowing: explicit

        System.out.println("Widened value: " + widened);
        System.out.println("Narrowed value: " + narrowed);
    }
}
