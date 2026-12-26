package org.example;

public class Truck extends Vehicle implements Refuelable{

    private double loadCapacity;


    public Truck(String brand, double loadCapacity) {
        super(brand);
        setLoadCapacity(loadCapacity);

    }

    public void setLoadCapacity(double loadCapacity) {
        if (loadCapacity > 0) {
            this.loadCapacity = loadCapacity;
        } else {
            this.loadCapacity = 5.0;
        }
    }

    public double getLoadCapacity() {
        return loadCapacity;
    }

    @Override
    public void refuel(int liters, FuelType fuelType) {
        if (liters > 0) {
            System.out.println("Грузовик " + getBrand() +
                    " заправлен на " + liters + " л. (" + fuelType.getTitle() + ")");
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("Грузовик: " + getBrand() +
                ", грузоподъемность: "  + loadCapacity + " т." +
                ", максимальная скорость: " + getSpeed() + " км/ч");
    }


}