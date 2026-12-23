package org.HomeWork20;

public class Vehicle {

    private final String brand;
    private int speed;

    public Vehicle(String brand) {
        this.brand = brand;
        this.speed = 100;
    }

    public void accelerate(int increment) {
        if (increment > 0) {
            this.speed += increment;
        }

    }

    public String getBrand() {
        return brand;
    }

    public int getSpeed() {
        return speed;
    }

    public void displayInfo() {
        System.out.println("Транспорт: " + brand + ", текущая скорость: " + speed + " км/ч");
    }

}
