package org.HomeWork21;


public class Main {
    public static void main(String[] args) {

        Car car = new Car("Toyota", 5);
        car.refuel(40);
        car.accelerate(80);
        car.displayInfo();



        Truck truck = new Truck("Peterbild", 40.0);
        truck.refuel(300);
        truck.accelerate(45);
        truck.displayInfo();

    }
}
