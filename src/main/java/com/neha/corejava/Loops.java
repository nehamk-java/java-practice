package com.neha.corejava;

public class Loops {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            System.out.println("For loop: " + i);
        }

        int count = 1;
        while (count <= 3) {
            System.out.println("While loop: " + count);
            count++;
        }

        int number = 1;
        do {
            System.out.println("Do-while: " + number);
            number++;
        } while (number <= 2);
    }
}
