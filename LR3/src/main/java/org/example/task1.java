package org.example;

import static java.lang.Math.*;

public class task1 {
    public static void calculate(double x, int N) {
        double S = 0;
        for (int n = 1; n <= N; n++) {
            int denominator = 2 * n + 1;
            if (denominator < 0) {
                utils.error(1, "знаменатель < 0");
                return;
            }
            double a = pow(-1, n) * pow(x, 2 * n -1) / utils.factorial(denominator);
            S += a;
        }
        utils.print(1, S);
    }
}
