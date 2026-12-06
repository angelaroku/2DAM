package ejercicioexamen;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.ProcessBuilder.Redirect;

public class EjercicioExamen {
    public static void main(String[] args) {
        try {
            // Si args está vacío, esto lanzará un ArrayIndexOutOfBoundsException inmediatamente
            ProcessBuilder pb = new ProcessBuilder("sort");
            pb.redirectInput(Redirect.INHERIT);
            pb.redirectOutput(new File(args[0])); 
            
            try {
                Process p = pb.start();    
                try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
                    
                    String comando = br.readLine();
                    boolean escomando = false;
                    String fin = "FIN";
                    
                    if (comando != null && comando.endsWith(System.lineSeparator())) {
                        comando = comando.substring(0, comando.length() - 1);
                        escomando = true;
                        
                        while (!comando.equals(fin)) {
                            p.destroy();
                        }
                    } else {
                        escomando = false;
                    }
                }
                p.waitFor();
                
            } catch (InterruptedException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }

        } catch (ArrayIndexOutOfBoundsException e) {
            // Aquí capturas el error si te olvidas de pasar el argumento
            System.out.println("Error: No se ha proporcionado la ruta del archivo en los argumentos.");
        }
    }
}