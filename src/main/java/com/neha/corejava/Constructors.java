package com.neha.corejava;

class Student {
    int id;
    String name;

    Student() {
        this(0, "Unknown");
    }

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println(id + " - " + name);
    }
}

public class Constructors {
    public static void main(String[] args) {
        new Student().display();
        new Student(1, "Neha").display();
    }
}
