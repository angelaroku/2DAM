package biblioteca;

public class Alumno extends Thread {
    private String nombre;
    private ControlBiblioteca biblioteca;
    private int librosQueNecesito;

    public Alumno(String nombre, ControlBiblioteca biblioteca, int librosQueNecesito) {
        this.nombre = nombre;
        this.biblioteca = biblioteca;
        this.librosQueNecesito = librosQueNecesito; // Máximo 2 según tu enunciado
    }

    @Override
    public void run() {
        // 1. INTENTAR COGER LIBROS
        // Sincronizamos sobre el objeto compartido 'biblioteca'
        synchronized (biblioteca) {
            // Mientras no haya suficientes libros, el hilo se espera
            while (biblioteca.librosDisponibles < librosQueNecesito) {
                System.out.println(nombre + " quiere " + librosQueNecesito + " libros, pero solo quedan " + biblioteca.librosDisponibles + ". Esperando...");
                try {
                    biblioteca.wait(); // El hilo se duerme y suelta el cerrojo de 'biblioteca'
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            // Cuando sale del bucle es porque hay libros suficientes
            biblioteca.librosDisponibles -= librosQueNecesito;
            System.out.println("📖 " + nombre + " ha cogido " + librosQueNecesito + " libros. Quedan: " + biblioteca.librosDisponibles);
        } // Aquí se cierra el bloque y se libera el cerrojo para que otros hilos entren

        // 2. TIEMPO DE LECTURA (Fuera del synchronized para no bloquear el revistero)
        try {
            Thread.sleep(2000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 3. DEVOLVER LIBROS
        synchronized (biblioteca) {
            biblioteca.librosDisponibles += librosQueNecesito;
            System.out.println("🔄 " + nombre + " ha devuelto " + librosQueNecesito + " libros. Quedan: " + biblioteca.librosDisponibles);
            
            // Avisamos a todos los alumnos que estaban en wait() para que comprueben otra vez
            biblioteca.notifyAll();
        }
    }
}
