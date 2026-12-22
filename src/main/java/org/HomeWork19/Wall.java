package org.HomeWork19;

public class Wall extends House {
    private String material;

    public Wall(int id, String name, String address, String material) {
        super(id, name, address);
        this.material = material;
    }

        public void printWallDetails() {

            System.out.println("Стена дома '" + name + "' (ID: " + getId() + "), материал: " + material);
        }


    }

