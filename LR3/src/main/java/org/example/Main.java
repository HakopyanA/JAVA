package org.example;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        System.out.print("Введите x и N: ");
        double x = sc.nextDouble();
        int N = sc.nextInt();

        if (N <= 0) {
            System.out.println("N должно быть > 0");
            sc.close();
            return;
        }

        task1.calculate(x, N);
        task3.calculate(x, N);
        task6.calculate(x, N);
        task9.calculate(x, N);
        task11.calculate(x, N);
        task14.calculate(x, N);

        sc.close();
    }
}
