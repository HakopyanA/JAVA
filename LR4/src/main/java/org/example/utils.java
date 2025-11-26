package org.example;

import java.util.Arrays;

public class utils {
    public static void printArrays(String name, double[] arr) {
        System.out.printf("%s ⮕ %s, размер: %d%n", name, Arrays.toString(arr), arr.length);
    }

    public static void error(String message) {
        System.out.println("ОШИБКА: " + message);
    }

    public static void error(int task, MathError e) {
        System.out.println(task + ") ОШИБКА: " + e.getMessage());
    }
}
