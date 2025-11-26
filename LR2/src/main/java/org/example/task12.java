package org.example;

import static java.lang.Math.*;

public class task12 {
    public static void calculate(double x, double a, double b){
        double y;
        if (x <= 1) {
            y = 2 * pow(x, 2) + a * cos(b * x);
        } else {
            double arg = pow(x, 3);
            if (cos(arg) == 0) {
                CalculatorUtils.printError(12, "tan(x³) - косинус = 0");
                return;
            }
            y = exp(x) + tan(arg);
        }
        CalculatorUtils.printResult(12, y);
    }
}
