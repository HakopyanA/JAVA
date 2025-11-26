package org.example;

import static java.lang.Math.*;

public class task15 {
    public static void calculate(double x, double a, double b){
        double y;
        if (x < 2) {
            y = sin(x + pow(a, 2));
        } else {
            double arg = pow(x, 2) + 2 * x + b;
            if (arg <= 0) {
                CalculatorUtils.printError(15, "ln(выражение <= 0)");
                return;
            }
            y = log(arg);
        }
        CalculatorUtils.printResult(15, y);
    }
}
