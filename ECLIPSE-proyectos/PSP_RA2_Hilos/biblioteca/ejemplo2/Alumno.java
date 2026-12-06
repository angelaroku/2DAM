package ejemplo2;

class Alumno extends Thread {
    private String nombre;
    private Biblioteca biblioteca;
    private int librosQueNecesito;

    public Alumno(String nombre, Biblioteca biblioteca, int librosQueNecesito) {
        this.nombre = nombre;
        this.biblioteca = biblioteca;
        this.librosQueNecesito = librosQueNecesito; // Máximo 2 libros
    }

    @Override
    public void run() {
        while (true) { // Bucle infinito
            
            // 1. INTENTAR COGER LIBROS
            synchronized (biblioteca) {
                while (biblioteca.librosDisponibles < librosQueNecesito) {
                    System.out.println(nombre + " quiere " + librosQueNecesito + " libros. Solo quedan " + biblioteca.librosDisponibles + ". Esperando...");
                    try {
                        biblioteca.wait(); // Espera a que devuelvan libros
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                // Coge los libros
                biblioteca.librosDisponibles -= librosQueNecesito;
                System.out.println("📖 " + nombre + " ha cogido " + librosQueNecesito + " libros. Quedan: " + biblioteca.librosDisponibles);
            }

            // 2. TIEMPO DE LECTURA (Fuera del synchronized)
            try {
                Thread.sleep(2000); 
            } catch (InterruptedException e) {}

            // 3. DEVOLVER LIBROS
            synchronized (biblioteca) {
                biblioteca.librosDisponibles += librosQueNecesito;
                System.out.println("🔄 " + nombre + " ha devuelto " + librosQueNecesito + " libros. Quedan: " + biblioteca.librosDisponibles);
                biblioteca.notifyAll(); // Despierta a otros alumnos
            }

            // 4. TIEMPO EN EL PATIO (Antes de volver a la biblioteca)
            try {
                System.out.println("⚽ " + nombre + " está en el patio jugando...");
                Thread.sleep(3000); 
            } catch (InterruptedException e) {}
            
        }
    }
}