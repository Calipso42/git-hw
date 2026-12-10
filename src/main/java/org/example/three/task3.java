package org.example.three;

public class task3 {

    public static void main(String[] args) {

        final double PRICE_PER_KG = 250.50; //цена за кг
        final double DISCOUNT = 0.10; //скидка
        final int MIN_KG_FOR_DISCOUNT = 10; //10кг нужно для получения скидки

        double weight = 11.0;
        double sum = weight * PRICE_PER_KG;

        if (weight >= MIN_KG_FOR_DISCOUNT) {
            sum = sum - (sum*DISCOUNT);
        }

        System.out.println("Итоговая стоимость: "+ sum);









    }

}
