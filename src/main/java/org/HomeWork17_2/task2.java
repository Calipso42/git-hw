package org.HomeWork17_2;


import java.util.Arrays;

public class task2 {
    public static void main(String[] args) {
        int array1[] = new int[10];
        for (int i = 0; i < array1.length; i++) {
            array1[i] = i + 1;
        }

        System.out.println(Arrays.toString(array1)); //выводит массив на экран


        int sum = 0;
        int min = array1[0];
        int max = array1[0];

        for (int num : array1) {
            sum += num;
            if (num < min) {
                min = num;
            }
            if (num > max) {
                max = num;
            }
        }
        double average = (double) sum / array1.length;

        System.out.println("Сумма: " + sum); //находим сумму
        System.out.println("Среднее: " + average);//находим среднее
        System.out.println("Минимум: " + min);//находим минимум
        System.out.println("Максимум: " + max);//находим максимум


        int even = 0;
        int odd = 0;
        for (int num : array1) {
            if (num % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        System.out.println("Количество чётных чисел: " + even);//считаем четные числа
        System.out.println("Количество нечётных чисел: " + odd);//считаем нечетные числа


        for (int i = 0; i < array1.length / 2; i++) {
            int temp = array1[i];
            array1[i] = array1[array1.length - 1 - i];
            array1[array1.length - 1 - i] = temp;
        }

        System.out.println(Arrays.toString(array1));//выводим развернутый массив на экран

        Arrays.sort(array1);
        System.out.println(Arrays.toString(array1));//выводим на экран отсортированный массив
    }

    }