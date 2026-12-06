package RA2_hilos;

public class Principal {
    public static void main(String[] args) {
        Fichero f1 = new Fichero("Fichero1");
        Fichero f2 = new Fichero("Fichero2");
        Fichero f3 = new Fichero("Fichero3");
        Fichero f4 = new Fichero("Fichero4");
        
        // Los hilos se crean pasando los recursos en el orden seguro del enunciado
        Thread usuario1 = new Thread(new Usuario("U1", f1, f3));
        Thread usuario2 = new Thread(new Usuario("U2", f1, f2));
        Thread usuario3 = new Thread(new Usuario("U3", f2, f4));
        Thread usuario4 = new Thread(new Usuario("U4", f3, f4));
        
        // Arrancamos todos los hilos concurrentemente
        usuario1.start();
        usuario2.start();
        usuario3.start();
        usuario4.start();
        
        // CONTROL DE FINALIZACIÓN (Obligatorio según la rúbrica para obtener el máximo de puntos)
        try {
            usuario1.join();
            usuario2.join();
            usuario3.join();
            usuario4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("--> Todos los usuarios han finalizado correctamente.");
    }
}