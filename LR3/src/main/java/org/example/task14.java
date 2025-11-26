package org.example;

import static java.lang.Math.*;

public class task14 {
    public static void calculate(double x, int N){
        if (x < -1 || x > 1) {
            utils.error(14, "условие: -1 <= x <= 1");
            return;
        }

        double S = 0;
        for (int n = 0; n <= N; n++){
            int denominator = 2 * n + 1;
            if (denominator == 0) {
                utils.error(14, "деление на 0");
                return;
            }
            double a = pow(-1, n) * pow(x, 2 * n + 1) * (1 + pow(x, 2)) / denominator;
            S += a;
        }
        utils.print(14, S);
    }
}
