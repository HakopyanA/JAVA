package org.example;

import static java.lang.Math.*;

public class task6 {
    public static void calculate(double x, int N) {
        double S = 1;
        for (int n = 1; n <= N; n++) {
            if (n < 0) {
                utils.error(6, "n < 0");
                return;
            }
            double a = pow(-1, n + 1) * pow(n, 2) * pow(x, n)/ utils.factorial(n);
            S += a;
        }
        utils.print(6, S);
    }
}
