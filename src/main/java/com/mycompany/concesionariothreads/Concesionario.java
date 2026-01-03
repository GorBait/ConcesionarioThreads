
package com.mycompany.concesionariothreads;

import java.util.concurrent.Semaphore;


public class Concesionario {
    
    private Semaphore semaforo;
    private final boolean [] cochelibre;

    public Concesionario(int numeroCoches) {
        
        this.cochelibre = new boolean[numeroCoches];
        this.semaforo = new Semaphore(numeroCoches, true);
        for (int i = 0; i < numeroCoches; i++) {
            cochelibre[i] = true;
        }
    }
    
    public int iniciarPrueba () throws InterruptedException  {
    semaforo.acquire();
    
    synchronized (cochelibre){
        for (int i = 0 ; i < cochelibre.length; i++){
            if (cochelibre[i]){
                cochelibre[i] = false;
                return i + 1;
            }
        }
    }
    
    semaforo.release();
    throw new IllegalStateException("No hay coches disponibles de momento");
}
    
    public void acabarPrueba(int numcoche) {
    synchronized (cochelibre) {
        if (numcoche >= 1 && numcoche <= cochelibre.length) {
            cochelibre[numcoche - 1] = true;
            semaforo.release();
          }
        }
    } 
}
