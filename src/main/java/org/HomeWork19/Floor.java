package org.HomeWork19;

public class Floor extends House{
    protected int floorNumber;

    public Floor(int id, String name, String address, int floorNumber){
        super(id, name, address);
        this.floorNumber = floorNumber;
    }

    public void printFloorInfo() {
        System.out.println("Этаж №" + floorNumber + " в ЖК «" + name + "»");
    }
}
