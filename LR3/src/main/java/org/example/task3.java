package org.example;

import static java.lang.Math.*;

public class task3 {
    public static void calculate(double x, int N){
        if (x <= -1 || x > 1) {
            utils.error(3, "условие: -1 < x <= 1");
            return;
        }

        double S = 0;
        for (int n = 0; n <= N; n++){
            int denominator = 4 * n + 1;
            if (denominator == 0) {
                utils.error(3, "деление на 0");
                return;
            }
            S += pow(x, 4 * n +1) / denominator;
        }
        utils.print(3, S);
    }
}
