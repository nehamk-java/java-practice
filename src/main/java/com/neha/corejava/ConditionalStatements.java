package com.neha.corejava;

public class ConditionalStatements {
    public static void main(String[] args) {
        int marks = 78;

        if (marks >= 85) {
            System.out.println("Grade: A");
        } else if (marks >= 60) {
            System.out.println("Grade: B");
        } else {
            System.out.println("Grade: C");
        }

        int day = 2;
        switch (day) {
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            default -> System.out.println("Other day");
        }
    }
}
