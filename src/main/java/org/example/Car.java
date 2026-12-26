package org.example;

public class Car extends Vehicle implements Refuelable{

    private int passengerCount;

    public Car(String brand, int passengerCount) {
        super(brand);
        setPassengerCount(passengerCount);
    }

    public void setPassengerCount(int passengerCount) {
        if (passengerCount >= 1 && passengerCount <= 8) {
            this.passengerCount = passengerCount;
        } else {
            this.passengerCount = 4;
        }
    }
    public int getPassengerCount () {
        return passengerCount;
    }

    @Override
    public void refuel(int liters, FuelType fuelType) {
        if (liters > 0) {
            System.out.println("Легковой автомобиль " + getBrand() +
                    " заправлен на " + liters + " л. (" + fuelType.getTitle() + ")");
        }
    }

    @Override
    public void displayInfo () {
        System.out.println("Легковой автомобиль: " + getBrand() +
                ", мест: " + passengerCount +
                ", максимальная скорость: " + getSpeed() + " км/ч");
    }
}

