
package com.mycompany.concesionariothreads;

import java.util.concurrent.ThreadLocalRandom;


public class Clientes implements Runnable {
    
    private final String nombre;
    private final Concesionario concesionario;

    public Clientes(String nom, Concesionario con ) {
        this.nombre = nom;
        this.concesionario = con; 
    }
    

    @Override
    public void run() {
        int coche = -1;
        
        try {
            coche = concesionario.iniciarPrueba();
            synchronized (System.out) {
                System.out.println(nombre + " comienza la prueba del vehiculo " + coche);
             }
            
            Thread.sleep(ThreadLocalRandom.current().nextInt(1000,7000));
            
        } catch (InterruptedException e){
            Thread.currentThread().interrupt();
            System.out.println(nombre + " interrumpido");
        } finally {
            if (coche != -1){
                concesionario.acabarPrueba(coche);
                synchronized (System.out) {
                    System.out.println(nombre + " termina la prueba del vehiculo " + coche);
                }
            }
        }
    }
    
}
