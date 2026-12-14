package com.neha.corejava;

public class Strings {
    public static void main(String[] args) {
        String message = "Java Backend Developer";

        System.out.println("Length: " + message.length());
        System.out.println("Uppercase: " + message.toUpperCase());
        System.out.println("Contains Java: " + message.contains("Java"));
        System.out.println("Substring: " + message.substring(0, 4));

        String first = "Java";
        String second = new String("Java");
        System.out.println("Use equals: " + first.equals(second));
        System.out.println("Ignore case: " + first.equalsIgnoreCase("JAVA"));

        StringBuilder builder = new StringBuilder("Spring");
        builder.append(" Boot");
        System.out.println(builder);
    }
}
