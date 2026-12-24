package org.HomeWork18;


public class Calculator {
    public static void main(String[] args) {

        System.out.println("Сумма двух чисел: " + sum(2.5, 3.5));
        System.out.println("Сумма трёх чисел: " + sum(1.2, 2.3, 3.5));
        System.out.println("Сумма четырёх чисел: " + sum(1.1, 2.2, 3.3, 4.4));
        double[] numbers = {2.0, 4.5, 6.0};
        System.out.println("Сумма элементов массива: " + sum(numbers[0], numbers[1], numbers[2]));
    }

    public static double sum(double a, double b) {
        return a + b;
    }

    public static double sum(double a, double b, double c) {
        return a + b + c;
    }

    public static double sum(double a, double b, double c, double d) {
        return a + b + c + d;






        }
    }
