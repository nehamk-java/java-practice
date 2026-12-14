package com.neha.corejava;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExample {
    public static void main(String[] args) {
        List<String> skills = new ArrayList<>();
        skills.add("Java");
        skills.add("Spring Boot");
        skills.add("MySQL");

        skills.remove("MySQL");
        for (String skill : skills) {
            System.out.println(skill);
        }
        System.out.println("Size: " + skills.size());
    }
}
