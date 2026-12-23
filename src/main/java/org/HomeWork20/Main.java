package org.HomeWork20;


public class Main {
    public static void main(String[] args) {

        Car car = new Car("Toyota", 5);
        car.accelerate(80);
        car.displayInfo();



        Truck truck = new Truck("Peterbild", 40.0);
        truck.accelerate(45);
        truck.displayInfo();

        }
    }
