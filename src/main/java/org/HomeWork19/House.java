package org.HomeWork19;

public class House {

    private int id;
    protected String name;
    String address;


    public House(int id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }
    public int getId() {
        return id;
    }
    public void showInfo() {
        System.out.println("Дом #" + id + ": " + name + ", адрес: " + address);







    }
}
