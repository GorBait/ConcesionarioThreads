
package com.mycompany.concesionariothreads;


public class main {

    public static void main(String[] args) throws InterruptedException {
        
       
        Concesionario concesionario = new Concesionario(4);
        
        Thread[] clientes = new Thread[9];
        for (int i = 0; i < 9; i++) {
            String nombreCliente = "Cliente " + (i + 1);

            
            clientes[i] = new Thread(new Clientes(nombreCliente, concesionario), nombreCliente);
            clientes[i].start();
        }
        
        for (Thread t : clientes) {
            t.join();
        }
        System.out.println("Todos los clientes han podido probar los coches.");
    }
}
