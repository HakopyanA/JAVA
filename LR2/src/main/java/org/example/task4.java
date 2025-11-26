package org.example;

import static java.lang.Math.*;

public class task4 {
    public static void calculate(double x, double a, double b) {
        double y;
        if (x <= 2) {
            double denominator = b + log(abs(x) + 1);
            if (denominator == 0) {
                CalculatorUtils.printError(4, "деление на 0 в ln(|x|+1) + b");
                return;
            }
            y = (a + pow(x, 2)) / denominator;
        } else {
            y = exp(-x) + pow(x, 2);
        }
        CalculatorUtils.printResult(4, y);
    }
}
