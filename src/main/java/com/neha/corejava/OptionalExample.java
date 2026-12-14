package com.neha.corejava;

import java.util.Optional;

public class OptionalExample {
    public static void main(String[] args) {
        String username = null;

        Optional<String> optionalName = Optional.ofNullable(username);
        System.out.println(optionalName.orElse("Guest"));
    }
}
