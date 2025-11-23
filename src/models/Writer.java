package models;

import java.util.ArrayList;

public class Writer extends Thread {
    private ArrayList<Integer> resource;
    private ControlAcces ram;
    private int id;

    public Writer(ArrayList<Integer> resource, ControlAcces ram, int id) {
        this.resource = resource;
        this.ram = ram;
        this.id = id;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            ram.startWriting();
            resource.add(i);
            System.out.println("Escritor " + this.id + " Escribiendo: " + i);
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            ram.finishWriting();
        }
    }
}
