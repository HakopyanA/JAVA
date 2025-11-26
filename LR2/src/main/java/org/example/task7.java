package org.example;

import static java.lang.Math.*;

public class task7 {
    public static void calculate(double x, double a, double b){
        double y;
        if (x > 3) {
            double atanValue = atan(a * x);
            if (atanValue == 0){
                CalculatorUtils.printError(7, "arctan(a * x) = 0 ⭢ деление на 0");
                return;
            }
            y = (a + x) / atanValue;
        } else {
            double cosVolue = cos(b + pow(x, 2));
            if (cosVolue == 0) {
                CalculatorUtils.printError(7, "cos(b + x²) = 0 ⭢ 1/cos²");
                return;
            }
            y = 1.0 / pow(cosVolue, 2);
        }
        CalculatorUtils.printResult(7, y);
    }
}
