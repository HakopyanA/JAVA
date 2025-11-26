package org.example;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        System.out.print("Введите x, a, b (через пробел): ");
        double x = sc.nextDouble();
        double a = sc.nextDouble();
        double b = sc.nextDouble();

        task1.calculate(x, a, b);
        task4.calculate(x, a, b);
        task7.calculate(x, a, b);
        task9.calculate(x, a, b);
        task12.calculate(x, a, b);
        task15.calculate(x, a, b);

        sc.close();
    }
}
