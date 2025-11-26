package org.example;

public class utils {
    public static double factorial(int n) {
        if (n < 0){
            System.out.println("ОШИБКА: факториал от отрицательного числа");
            return 1;
        }
        double f = 1;
        for (int i = 2; i <= n; i++) {
            f *= i;
        }
        return f;
    }

    public static void print(int task, double result) {
        System.out.printf("%d) S = %.10f%n", task, result);
    }

    public static void error(int task, String message) {
        System.out.println(task + ") ОШИБКА: " + message);
    }
}
