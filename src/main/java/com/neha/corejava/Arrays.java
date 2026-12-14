package com.neha.corejava;

import java.util.Arrays;

public class Arrays {
    public static void main(String[] args) {
        int[] numbers = {30, 10, 40, 20};

        System.out.println("First element: " + numbers[0]);
        System.out.println("Array length: " + numbers.length);

        for (int number : numbers) {
            System.out.println(number);
        }

        java.util.Arrays.sort(numbers);
        System.out.println("Sorted: " + java.util.Arrays.toString(numbers));
    }
}
