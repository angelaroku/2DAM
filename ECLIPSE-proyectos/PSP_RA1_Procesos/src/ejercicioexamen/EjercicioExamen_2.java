package ejercicioexamen;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.ProcessBuilder.Redirect;

public class EjercicioExamen_2 {
    public static void main(String[] args) {
        // Validamos que nos pasen el argumento del archivo para evitar un Crash
        if (args.length == 0) {
            System.out.println("Por favor, introduce la ruta del archivo como argumento.");
            return;
        }

        
        ProcessBuilder pb = new ProcessBuilder("sort");
        // Hereda la entrada para que puedas escribir en la consola lo que quieres ordenar
        pb.redirectInput(Redirect.INHERIT); 
        
        // NOTA: Si rediriges la salida al archivo aquí, p.getInputStream() estará vacío.
        // Es mejor leerlo en el programa y luego escribirlo, o dejar que el proceso lo haga solo.
        
        try {
            Process p = pb.start();    
            
            // Usamos un BufferedWriter para guardar el resultado en el archivo args[0]
            try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()));
                 BufferedWriter bw = new BufferedWriter(new FileWriter(new File(args[0])))) {
                
                String linea;
                // Leemos línea a línea lo que devuelve el comando 'sort'
                while ((linea = br.readLine()) != null) {
                    // Si el usuario escribe "FIN" (en mayúsculas o minúsculas), rompemos el bucle
                    if (linea.equalsIgnoreCase("FIN")) {
                        p.destroy(); // Cerramos el proceso
                        break;
                    }
                    
                    // Escribimos el resultado ordenado en el archivo
                    bw.write(linea);
                    bw.newLine();
                }
            } // El BufferedReader y BufferedWriter se cierran automáticamente aquí
            
            // Esperamos a que el proceso termine
            int exitCode = p.waitFor();
            System.out.println("Proceso terminado con código: " + exitCode);
            
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}
