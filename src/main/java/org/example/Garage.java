package org.example;

import java.util.ArrayList;
import java.util.List;

public class Garage<T extends Vehicle> {
    private final List<T> vehicles = new ArrayList<>();

    public void addVehicle(T vehicle) {
        vehicles.add(vehicle);
    }

    public void showAllVehicles() {
        for (T vehicle : vehicles) {
            vehicle.displayInfo();
        }
    }
}