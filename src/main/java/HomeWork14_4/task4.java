package HomeWork14_4;

public class task4 {

    //Вывести високосный год или нет
    public static void main(String[] args) {

        int year = 2024;

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(year + " был високосным годом");
        } else {
            System.out.println(year + " не был високосным годом");
        }
    }

}

