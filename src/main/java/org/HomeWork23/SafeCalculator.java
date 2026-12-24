package org.HomeWork23;


import java.util.Scanner;

public class SafeCalculator {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Введите число: ");
            double a = Double.parseDouble(scanner.next().replace(',', '.'));

            System.out.print("Введите операцию (+, -, *, /): ");
            String operation = scanner.next();

            System.out.print("Введите число: ");
            double b = Double.parseDouble(scanner.next().replace(',', '.'));

            double result = 0;

            switch (operation) {
                case "+":
                    result = a + b;
                    break;
                case "-":
                    result = a - b;
                    break;
                case "*":
                    result = a * b;
                    break;
                case "/":
                    if (b == 0) {
                        throw new ArithmeticException("На ноль делить нельзя!");
                    }
                    result = a / b;
                    break;
                default:
                    throw new IllegalArgumentException("Неизвестная операция: " + operation);
            }

            if (Double.isInfinite(result)) {
                throw new ArithmeticException("Переполнение! Результат слишком большой.");
            }

            System.out.println("Результат: " + result);

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: нужно вводить только числа!");
        } catch (ArithmeticException e) {
            System.out.println("Математическая ошибка: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка ввода: " + e.getMessage());
        } finally {
            System.out.println("Работа калькулятора завершена.");
        }
    }
}