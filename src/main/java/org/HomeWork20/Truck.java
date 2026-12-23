package org.HomeWork20;

public class Truck extends Vehicle{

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
    public void displayInfo() {
        System.out.println("Грузовик: " + getBrand() +
                ", грузоподъемность: "  + loadCapacity + " т." +
                ", максимальная скорость: " + getSpeed() + " км/ч");
    }


}
