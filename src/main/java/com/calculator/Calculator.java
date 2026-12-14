
package com.calculator;

public class Calculator {

    public int add(int a, int b) {
        int result = a + b;
        return result;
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

    // Duplicate code for SonarQube demonstration
    public int calculateAgain(int a, int b) {
        int result = a + b;
        return result;
    }

    public int calculateOnceMore(int a, int b) {
        int result = a + b;
        return result;
    }

    public int calculateAgainTwo(int a, int b) {
        int result = a + b;
        return result;
    }
    public int calculateAgainTwo(int a, int b) {
        int result = a + b;
        return result;
    }
}
