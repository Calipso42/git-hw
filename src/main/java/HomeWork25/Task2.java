package HomeWork25;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Task2 {
    public static void main (String[] args) {

        List<List<String>> flatList = Arrays.asList(
                Arrays.asList("Глобус", "Java","AQA"),
                Arrays.asList("Глобус", "Junior","AQA"),
                Arrays.asList("Middle", "Глобус","Senior")


        );

        List<String> result=flatList.stream()
                .flatMap(List::stream)
                .distinct()
                .sorted(Comparator.comparingInt(String::length))
                .collect(Collectors.toList());

        System.out.println("Результат: " + result);









    }




}
