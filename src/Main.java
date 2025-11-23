import models.Reader;
import models.Writer;
import models.ControlAcces;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Integer> resource = new ArrayList<>();
        ControlAcces ram = new ControlAcces();

        // Crear escritores
        Writer w1 = new Writer(resource, ram, 1);
        Writer w2 = new Writer(resource, ram, 2);

        // Crear lectores
        Reader r1 = new Reader(resource, ram, 1);
        Reader r2 = new Reader(resource, ram, 2);

        // Iniciar los hilos
        w1.start();
        w2.start();
        r1.start();
        r2.start();
    }
}
