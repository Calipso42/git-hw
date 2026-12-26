package org.example;


public class Main {
    public static void main(String[] args) {

        Car car = new Car("Toyota", 5);
        car.refuel(40, FuelType.PETROL);
        car.accelerate(80);

        Truck truck = new Truck("Peterbild", 40.0);
        truck.refuel(300, FuelType.DIESEL);
        truck.accelerate(45);

        System.out.println("Гараж только для легковых автомобилей");
        Garage<Car> carGarage = new Garage<>();
        carGarage.addVehicle(car);
        carGarage.showAllVehicles();

        System.out.println("Общий гараж");
        Garage<Vehicle> fleet = new Garage<>();
        fleet.addVehicle(car);
        fleet.addVehicle(truck);
        fleet.showAllVehicles();

    }
}
