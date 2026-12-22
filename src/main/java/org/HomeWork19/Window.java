package org.HomeWork19;

public class Window extends House {

    protected int glassLayers;

    public Window(int id, String name, String address, int glassLayers) {
        super(id, name, address);
        this.glassLayers = glassLayers;
    }

    public void openWindow() {
        System.out.println("Установить окно в доме по адресу: " + address + " (слоёв стекла: " + glassLayers + ")");
    }
}
