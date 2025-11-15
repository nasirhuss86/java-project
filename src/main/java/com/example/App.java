package com.example;

public class App {
    public static void main(String[] args) {
        System.out.println("Hello, Java project!");
        int a = 2, b = 3;
        System.out.println(a + " + " + b + " = " + add(a, b));
    }

    /**
     * Simple add method used by the test.
     */
    public static int add(int x, int y) {
        return x + y;
    }
}
