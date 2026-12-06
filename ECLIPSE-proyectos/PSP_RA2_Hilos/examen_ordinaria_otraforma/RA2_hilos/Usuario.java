package RA2_hilos;

public class Usuario implements Runnable {
    private String nombre;
    private Fichero f1, f2;

    public Usuario(String nombre, Fichero f1, Fichero f2) {
        this.nombre = nombre;
        this.f1 = f1;
        this.f2 = f2;
    }

    @Override
    public void run() {
        // Bloqueamos el primer fichero asignado
        synchronized(f1) {
            System.out.println("El usuario " + nombre + " tiene el fichero " + f1.getNombre());
            
            // Bloqueamos el segundo fichero asignado
            synchronized(f2) {
                System.out.println("El usuario " + nombre + " tiene el fichero " + f2.getNombre());
                
                // Simulación del trabajo (bajado a 2 segundos para que el examen corra rápido)
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } // Aquí se libera f2
        } // Aquí se libera f1
        
        System.out.println(nombre + " termina.");
    }
}