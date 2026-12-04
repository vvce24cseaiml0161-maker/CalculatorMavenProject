
package com.example;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return (double) a / b;
    }

    public static void main(String[] args) {

        Calculator cal = new Calculator();

        int a = 20;
        int b = 10;

        System.out.println("Addition: " + cal.add(a, b));
        System.out.println("Subtraction: " + cal.subtract(a, b));
        System.out.println("Multiplication: " + cal.multiply(a, b));
        System.out.println("Division: " + cal.divide(a, b));
    }
}
