package org.example;

import static java.lang.Math.*;

public class task9 {
    public static void calculate(double x, int N){
        if (x < -1 || x >= 1) {
            utils.error(9, "условие: -1 <= x < 1");
            return;
        }

        double S = 0;
        for (int n = 1; n <= N; n++){
            double base = 1 + 1.0 / n;
            if (base <= 0) {
                utils.error(9, "основание <= 0");
                return;
            }
            double exp = pow(x, 2 * n + 1);
            S += pow(base, exp);
        }
        S *= 2;
        utils.print(9, S);
    }
}
