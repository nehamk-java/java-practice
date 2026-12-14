package com.neha.corejava;

import java.util.HashMap;
import java.util.Map;

public class HashMapExample {
    public static void main(String[] args) {
        Map<Integer, String> employees = new HashMap<>();
        employees.put(101, "Neha");
        employees.put(102, "Rahul");

        System.out.println("Employee 101: " + employees.get(101));

        for (Map.Entry<Integer, String> entry : employees.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}
