package org.example;

public class CalculatorUtils {
    public static void printResult(int taskNumber, double result) {
        System.out.printf("%d) y = %.6f%n", taskNumber, result);
    }

    public static void printError(int taskNumber, String message) {
        System.out.printf("%d) ОШИБКА: %s%n", taskNumber, message);
    }
}
