package com.example;

/**
 * Minimal test harness that runs the App.add method and exits with non-zero
 * status if the test fails. This avoids adding a test framework dependency.
 */
public class AppTest {
    public static void main(String[] args) {
        int result = App.add(2, 3);
        if (result != 5) {
            System.err.println("Test failed: expected 5 but got " + result);
            System.exit(1);
        }
        System.out.println("App.add test passed");
    }
}
