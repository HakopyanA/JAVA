package org.example;

import static java.lang.Math.*;

public class task9 {
    public static void calculate(double x, double a, double b){
        double y;
        if (x >= 2){
            if (a * x < 0){
                CalculatorUtils.printError(9, "√(a * x) при a * x = 0");
                return;
            }
            double inner = 1 + x * sqrt(a * x);
            if (inner < 0) {
                CalculatorUtils.printError(9, "подкоренное выражение < 0");
                return;
            }
            y = sqrt(inner);
        } else {
            y = a * sin(b * x) + 3;
        }
        CalculatorUtils.printResult(9, y);
    }
}
