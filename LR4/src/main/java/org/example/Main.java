package org.example;

public class Main {
    public static void main(String[] args) {
        double[] A = {5.5, 2.5, 4.6, 7.2, 5.8, 9.4};
        double[] B = {1.2, 3.4, 2.8, 4.0, 5.1};
        double[] C = {9.9, 9.1, 10.2, 10.5, 11.0};

        System.out.println("Удаление 'лишних' элементов (по возрастанию)");

        double[] Ares = ArrayProcessor.process(A);
        double[] Bres = ArrayProcessor.process(B);
        double[] Cres = ArrayProcessor.process(C);

        utils.printArrays("Массив A", Ares);
        utils.printArrays("Массив B", Bres);
        utils.printArrays("Массив C", Cres);
    }
}