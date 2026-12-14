package com.neha.corejava;

class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

public class CustomException {
    static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be at least 18");
        }
        System.out.println("Eligible");
    }

    public static void main(String[] args) {
        try {
            validateAge(16);
        } catch (InvalidAgeException exception) {
            System.out.println(exception.getMessage());
        }
    }
}
