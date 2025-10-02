package org.example;

public class Calculator {

    private int lastResult;

    public int add(int a, int b) {
        lastResult =  a + b;
        return lastResult;
    }

    public int subtract(int a, int b) {
        lastResult =  a - b;
        return lastResult;
    }

    public int multiply(int a, int b) {
        lastResult =  a * b;
        return lastResult;
    }

    public int divide(int a, int b) {
        validateNotZero(b);
        lastResult =  a / b;
        return lastResult;
    }

    public int getLastResult() {
        return lastResult;
    }

    public void clearHistory() {
        lastResult = 0;
    }

    private void validateNotZero(int divisor) {
        if (divisor == 0) {
            throw new IllegalArgumentException("0으로 나눌 수 없습니다");
        }
    }
}