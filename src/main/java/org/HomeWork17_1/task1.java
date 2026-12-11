package org.HomeWork17_1;


public class task1 {
    public static void main(String[] args) {

//Найти первое число от 10, которое делится на 7, пропуская чётные.

        for (int i = 10; ; i++) {
            if (i % 2 == 0) {
                continue;
            }
            if (i % 7 == 0) {
                System.out.println(i);
                break;
            }

        }
    }
}