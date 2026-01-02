package trabajo.servicios.y.procesos;

import java.util.concurrent.Semaphore;

public class concesionario {
    public static void main(String[] args) {
        Semaphore semaforo = new Semaphore(4); 
        
        boolean[] vehiculos = {true, true, true, true}; 

        for (int i = 1; i <= 9; i++) { 
            Cliente c = new Cliente("Cliente " + i, semaforo, vehiculos);
            c.start();
        }
    }
}