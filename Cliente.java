/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajo.servicios.y.procesos;

import java.util.concurrent.Semaphore;
import java.util.Random;

class Cliente extends Thread {
    private String nombre;
    private Semaphore semaforo;
    private boolean[] vehiculos;

    public Cliente(String nombre, Semaphore semaforo, boolean[] vehiculos) {
        this.nombre = nombre;
        this.semaforo = semaforo;
        this.vehiculos = vehiculos;
    }

    @Override
    public void run() {
        try {
            semaforo.acquire();
            
            int idVehiculo = -1;
            
            synchronized (vehiculos) {
                for (int i = 0; i < vehiculos.length; i++) {
                    if (vehiculos[i]) { 
                        vehiculos[i] = false; 
                        idVehiculo = i + 1; 
                        break;
                    }
                }
            }

            System.out.println(nombre + "... probando vehiculo... " + idVehiculo); 
            Thread.sleep(new Random().nextInt(2000) + 1000);

            System.out.println(nombre + "... termino de probar el vehiculo... " + idVehiculo); 
            synchronized (vehiculos) {
                vehiculos[idVehiculo - 1] = true;
            }

            semaforo.release();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}