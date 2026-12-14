package com.neha.corejava;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileHandlingExample {
    public static void main(String[] args) {
        Path filePath = Path.of("core-java-example.txt");

        try {
            Files.writeString(filePath, "Learning Core Java file handling");
            String content = Files.readString(filePath);
            System.out.println(content);
        } catch (IOException exception) {
            System.out.println("File operation failed: " + exception.getMessage());
        }
    }
}
