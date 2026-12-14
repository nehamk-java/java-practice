package com.neha.corejava;

import java.util.List;

public class LambdaAndStreams {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        numbers.forEach(number -> System.out.println(number));

        List<Integer> evenNumbers = numbers.stream()
                .filter(number -> number % 2 == 0)
                .map(number -> number * 10)
                .toList();

        System.out.println("Even numbers multiplied by 10: " + evenNumbers);
    }
}
