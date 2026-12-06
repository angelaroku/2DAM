package RA3_servidor;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        
        // Creamos el Scanner para leer la matrícula que el usuario teclee por consola
        Scanner teclado = new Scanner(System.in);
        System.out.print("Introduce la matrícula a validar (ej. 1234BCD): ");
        String matriculaEnviar = teclado.nextLine();
        
        // Usamos try-with-resources para que Java cierre automáticamente el socket y los flujos al terminar
        try (
            // INTENTO DE CONEXIÓN: Se conecta a la IP "localhost" (mi propio PC) y al puerto 8888 donde escucha el servidor
            Socket socket = new Socket("localhost", 8888);
            
            // 1. FLUJOS DE SALIDA (Para enviar la matrícula al servidor)
            // Traductor: Convierte los caracteres del texto a bytes que viajan por la red
            OutputStreamWriter osw = new OutputStreamWriter(socket.getOutputStream());
            // Almacén en memoria (Buffer): Agrupa los datos para enviarlos de forma eficiente
            BufferedWriter bw = new BufferedWriter(osw);
            
            // 2. FLUJOS DE ENTRADA (Para recibir la respuesta que nos mande el servidor)
            // Traductor: Convierte los bytes de respuesta que llegan de la red en caracteres legibles
            InputStreamReader isr = new InputStreamReader(socket.getInputStream());
            // Almacén en memoria (Buffer): Nos permite usar .readLine() para leer el texto completo hasta el salto de línea
            BufferedReader br = new BufferedReader(isr)
        ) {
            System.out.println("Conectado al servidor. Enviando matrícula...");
            
            // ENVIAR DATOS: Escribimos la matrícula en el buffer
            bw.write(matriculaEnviar);
            
            // ¡CRUCIAL!: Añadimos un salto de línea (\n). 
            // Si no lo pones, el servidor se quedará bloqueado en su 'br.readLine()' esperando a que la línea termine.
            bw.newLine();
            
            // ¡EMPUJAR DATOS!: Obliga al buffer a vaciarse y enviar los datos inmediatamente por la red
            bw.flush();
            
            System.out.println("Matrícula enviada. Esperando respuesta del servidor...");
            
            // RECIBIR DATOS: El cliente se bloquea aquí esperando a que el servidor le responda un texto terminado en \n
            String respuestaServidor = br.readLine();
            
            // Mostramos el veredicto final del servidor por la pantalla del cliente
            System.out.println("\n[RESPUESTA DEL SERVIDOR]: " + respuestaServidor);
            
        } catch (IOException e) {
            // Gestión de errores requerida por la rúbrica (Ej: si el servidor está apagado o el puerto es erróneo)
            System.err.println("Error en el cliente: No se pudo conectar o se cortó la comunicación con el servidor.");
            e.printStackTrace();
        } finally {
            // Cerramos el teclado para liberar el recurso del sistema
            teclado.close();
        }
    }
}
