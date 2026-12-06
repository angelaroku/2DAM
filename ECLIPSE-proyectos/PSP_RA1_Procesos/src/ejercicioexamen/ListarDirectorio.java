package ejercicioexamen;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class ListarDirectorio {

    public static void main(String[] args) {
        
        // 1. CRITERIO: Uso de parámetros (Validación)
        // Comprobamos si se ha recibido exactamente un parámetro (la ruta del directorio)
        if (args.length != 1) {
            System.err.println("Error: Debes proporcionar la ruta de un directorio como parámetro.");
            System.err.println("Uso: java ListarDirectorio <ruta_del_directorio>");
            System.exit(1); // Terminamos la ejecución si no se cumple el requisito
        }

        // Guardamos el parámetro recibido
        String rutaDirectorio = args[0];

        // 2. CRITERIO: Uso correcto de ProcessBuilder
        // Configuramos el comando de Linux: "ls" seguido de la ruta del directorio
        ProcessBuilder pb = new ProcessBuilder("ls", rutaDirectorio);

        try {
            // Iniciamos el proceso del sistema operativo
            Process proceso = pb.start();

            // Canalizamos la salida estándar (stdout) del proceso hijo
            // Usamos InputStreamReader y BufferedReader para leer el flujo de datos línea a línea
            BufferedReader lector = new BufferedReader(new InputStreamReader(proceso.getInputStream()));
            
            String linea;
            System.out.println("--- Contenido del directorio: " + rutaDirectorio + " ---");
            while ((linea = lector.readLine()) != null) {
                System.out.println(linea);
            }
            lector.close(); // Cerramos el stream de lectura

            // Esperamos a que el proceso termine y capturamos su código de salida
            int codigoSalida = proceso.waitFor();
            
            if (codigoSalida != 0) {
                System.err.println("\nEl comando 'ls' terminó con un código de error: " + codigoSalida);
                System.err.println("Asegúrate de que la ruta del directorio existe y tienes permisos.");
            }

        } catch (IOException e) {
            System.err.println("Error de Entrada/Salida al intentar ejecutar el proceso: " + e.getMessage());
        } catch (InterruptedException e) {
            System.err.println("El proceso fue interrumpido de forma inesperada: " + e.getMessage());
            Thread.currentThread().interrupt(); // Buena práctica para restaurar el estado de interrupción
        }
    }
}