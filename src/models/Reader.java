package models;

import java.util.ArrayList;

public class Reader extends Thread {

    private final ArrayList<Integer> resource;
    private final ControlAcces ram;
    private final int id;

    public Reader(ArrayList<Integer> resource, ControlAcces ram, int id) {
        this.resource = resource;
        this.ram = ram;
        this.id = id;
    }

    @Override
    public void run() {

        ram.startReading();

        synchronized (resource) {
            for (int i = 0; i < resource.size(); i++) {
                System.out.println("Lector " + id + " leyendo: " + resource.get(i));

                try {
                    Thread.sleep(200 + (int)(Math.random() * 200));
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }

        System.out.println("Lector " + id + " terminó de leer");
        ram.finishReading();
    }
}
