package org.example;

import static java.lang.Math.*;

public class task11 {
    public static void calculate(double x, int N){
        if (x < -1 || x > 1) {
            utils.error(11, "условие: -1 <= x <= 1");
            return;
        }

        double S = 0;
        for (int n = 1; n <= N; n++){
            int denominator = 2 * n + 1;
            if (denominator < 0) {
                utils.error(11, "знаменатель < 0");
                return;
            }
            double a = (2 * n + 1) * pow(x, 2 * n + 1) / utils.factorial(denominator);
            S += a;
        }
        S += atan(2);
        utils.print(11, S);
    }
}
