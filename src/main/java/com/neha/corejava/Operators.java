package com.neha.corejava;

public class Operators {
    public static void main(String[] args) {
        int a = 20, b = 6;

        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Remainder: " + (a % b));
        System.out.println("Greater: " + (a > b));
        System.out.println("Logical AND: " + (a > 10 && b < 10));

        int count = 5;
        count++;
        System.out.println("Incremented count: " + count);
    }
}
