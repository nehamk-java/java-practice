package com.neha.corejava;

public class Methods {
    static int add(int a, int b) {
        return a + b;
    }

    static void greet(String name) {
        System.out.println("Hello, " + name);
    }

    public static void main(String[] args) {
        greet("Neha");
        System.out.println("Sum: " + add(10, 20));
    }
}
