package org.HomeWork19;


public class Main {
    public static void main(String[] args) {
        Wall wall = new Wall(1, "ЖК Солнечный", "ул. Ленина, 10", "Кирпич");
        Window window = new Window(1, "ЖК Солнечный", "ул. Ленина, 10", 3);
        Floor floor = new Floor(1, "ЖК Солнечный", "ул. Ленина, 10", 5);

        wall.showInfo();
        wall.printWallDetails();
        window.openWindow();
        floor.printFloorInfo();

    }
}