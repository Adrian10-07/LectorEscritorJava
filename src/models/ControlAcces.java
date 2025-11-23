package models;

public class ControlAcces {

    private int activeReaders;
    private boolean isWriting;

    public ControlAcces() {
        this.activeReaders = 0;
        this.isWriting = false;
    }

    //LECTORES
    public synchronized void startReading() {

        while (isWriting) {
            System.out.println("Lector esperando: hay escritor activo...");
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        activeReaders++;
        System.out.println("Lector inicia lectura. Lectores actuales: " + activeReaders);

        notifyAll();
    }

    public synchronized void finishReading() {
        activeReaders--;
        System.out.println("Lector termina lectura. Lectores restantes: " + activeReaders);

        if (activeReaders == 0) {
            notifyAll();
        }
    }

    //ESCRITORES
    public synchronized void startWriting() {

        while (isWriting || activeReaders > 0) {
            System.out.println("Escritor esperando: lectores activos o escritor activo...");
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        isWriting = true;
        System.out.println("Escritor inicia escritura.");
    }

    public synchronized void finishWriting() {
        isWriting = false;
        System.out.println("Escritor termina escritura.");
        notify();
    }
}
