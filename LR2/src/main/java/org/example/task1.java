package org.example;

import static java.lang.Math.*;

public class task1 {
    public static void calculate(double x, double a, double b){
        double y;
        if (x <= 3) {
            if (x <= 0) {
                CalculatorUtils.printError(1, "ln(x) при x <= 0");
                return;
            }
            y = b + 2 * log(x);
        } else {
            y = pow(x, 2) / (x + a);
        }
        CalculatorUtils.printResult(1, y);
    }
}
