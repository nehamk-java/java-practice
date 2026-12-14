package com.neha.corejava;

import java.util.HashSet;
import java.util.Set;

public class HashSetExample {
    public static void main(String[] args) {
        Set<String> cities = new HashSet<>();
        cities.add("Mysore");
        cities.add("Bengaluru");
        cities.add("Mysore"); // Duplicate is ignored

        System.out.println(cities);
    }
}
