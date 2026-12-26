package org.example;

public enum FuelType {
    PETROL("бензин"),
    DIESEL("дизель"),
    ELECTRIC("электричество");

    private final String title;

    FuelType(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
