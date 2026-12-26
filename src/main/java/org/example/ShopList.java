package org.example;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ShopList {
    public static void main(String[] args) {

        List<String> shopList = new ArrayList<>();
        shopList.add("Хлеб");
        shopList.add("Молоко");
        shopList.add("Сыр");
        shopList.add("Молоко");
        shopList.add("Яйца");
        shopList.add("Колбаса");

        System.out.println("Создан список покупок: " + shopList);

        removeAllOccurrences(shopList, "Молоко");

        System.out.println("Удалим повторы и останется: " + shopList);

    }

    public static void removeAllOccurrences(List<String> list, String itemToRemove) {
        list.removeAll(Collections.singleton(itemToRemove));
    }
}
