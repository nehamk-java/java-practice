package com.neha.corejava;

class Employee {
    int id;
    String name;

    void display() {
        System.out.println(id + " - " + name);
    }
}

public class ClassAndObject {
    public static void main(String[] args) {
        Employee employee = new Employee();
        employee.id = 101;
        employee.name = "Neha";
        employee.display();
    }
}
