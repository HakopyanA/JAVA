package org.example;

import java.util.ArrayList;
import java.util.List;

public class ArrayProcessor {
    public static double[] process(double[] A) {
        try {
            if (A == null) {
                throw new MathError("Массив не должен быть null");
            }
            if (A.length == 0) {
                return new double[0];
            }

            List<Double> result = new ArrayList<>();
            result.add(A[0]);

            for (int i = 1; i < A.length; i++) {
                double last = result.get(result.size() - 1);
                if (A[i] > last) {
                    result.add(A[i]);
                }
            }

            double[] res = new double[result.size()];
            for (int i = 0; i < result.size(); i++) {
                res[i] = result.get(i);
            }
            return res;
        } catch (Exception e) {
            utils.error(7, new MathError("ОШИБКА в ArrayProcessor: " + e.getMessage()));
            return new double[0];
        }
    }
}
