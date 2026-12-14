package com.neha.corejava;

public class WrapperClasses {
    public static void main(String[] args) {
        int primitiveValue = 100;
        Integer wrapperValue = primitiveValue; // Autoboxing

        int convertedValue = wrapperValue; // Unboxing
        String text = "250";
        int parsedValue = Integer.parseInt(text);

        System.out.println(wrapperValue);
        System.out.println(convertedValue);
        System.out.println(parsedValue);
    }
}
