package com.neha.corejava;

abstract class Shape {
    abstract double area();

    void description() {
        System.out.println("Calculating shape area");
    }
}

class Circle extends Shape {
    private final double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

public class Abstraction {
    public static void main(String[] args) {
        Shape shape = new Circle(5);
        shape.description();
        System.out.println("Area: " + shape.area());
    }
}
