package ejercicioexamen;

import java.io.IOException;
// Ejercicio tipo examen extraextra

public class EjercicioPing {
    public static void main(String[] args) {
        
        // 1. Controlar la entrada (Validación)
        if (args.length != 1) {
            System.out.println("Error: Debes introducir una IP o dominio.");
            return; // Cierre limpio como el del profesor
        }
        
        // 2. Crear el ProcessBuilder con el comando y sus argumentos
        // "ping", "-c", "4" -> indica que haga 4 peticiones en Linux
        ProcessBuilder pb = new ProcessBuilder("ping", "-c", "4", args[0]);
        
        // 3. Redirigir la salida directamente a la pantalla
        pb.inheritIO();
        
        try {
            // 4. Ejecutar el proceso
            Process p = pb.start();
            
            // 5. Esperar a que termine el ping
            p.waitFor();
            
        } catch (IOException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}