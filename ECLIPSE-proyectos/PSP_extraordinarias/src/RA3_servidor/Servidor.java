package RA3_servidor;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {

    public static void main(String[] args) {
        
        try {
            // Se crea el socket del servidor escuchando en el puerto 8888
            ServerSocket server = new ServerSocket(8888);
            System.out.println("Servidor escuchando en el puerto 8888...");
            
            Socket socket = null;
            
            // Bucle infinito: se queda esperando conexiones de clientes
            while ((socket = server.accept()) != null) {
                System.out.println("Petición recibida desde: " + socket.getRemoteSocketAddress());
                
                // Guardamos el socket en una variable final para poder usarlo de forma segura dentro del hilo
                final Socket clienteSocket = socket; 
                
                // CREACIÓN DE HILO: Para atender múltiples clientes a la vez sin bloquear el bucle principal
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        // El try-with-resources abre y cerrará automáticamente todos los flujos al terminar
                        try (
                            // 1. FLUJOS DE ENTRADA (Para recibir la matrícula del cliente)
                            // Canal binario nativo del socket (recibe bytes puros)
                            InputStream is = clienteSocket.getInputStream();
                            // Traductor: Transforma esos bytes puros en caracteres (letras/números)
                            InputStreamReader rs = new InputStreamReader(is);
                            // Almacén en memoria (Buffer): Agrupa los caracteres para poder leer líneas completas con .readLine()
                            BufferedReader br = new BufferedReader(rs);
                            
                            // 2. FLUJOS DE SALIDA (Para enviar la respuesta al cliente)
                            // Canal binario nativo del socket (envía bytes puros)
                            OutputStream os = clienteSocket.getOutputStream();
                            // Traductor: Transforma los caracteres que escribimos en bytes aptos para la red
                            OutputStreamWriter ws = new OutputStreamWriter(os);
                            // Almacén en memoria (Buffer): Optimiza el envío agrupando el texto antes de mandarlo
                            BufferedWriter bw = new BufferedWriter(ws)
                        ) {
                            
                            // LEER DATOS: Espera a que el cliente mande texto terminado en un salto de línea (\n)
                            String matricula = br.readLine();
                            System.out.println("Matrícula recibida en hilo: " + matricula);
                            
                            // PROCESAMIENTO: Validamos utilizando nuestra función de Expresión Regular
                            String respuesta;
                            if (validarMatricula(matricula)) {
                                respuesta = "La matrícula " + matricula + " es correcta";
                            } else {
                                respuesta = "La matrícula " + matricula + " no es correcta";
                            }
                            
                            // ENVIAR RESPUESTA AL CLIENTE
                            bw.write(respuesta); // Escribe la cadena de texto en el buffer
                            bw.newLine();        // Añade el salto de línea (obligatorio para que el br.readLine() del cliente sepa que terminó)
                            bw.flush();          // Vacía el buffer empujando los datos inmediatamente a través de la red
                            
                        } catch (IOException e) {
                            System.err.println("Error al atender al cliente: " + e.getMessage());
                        } finally {
                            // Asegura el cierre del socket individual de este cliente
                            try {
                                if (!clienteSocket.isClosed()) {
                                    clienteSocket.close();
                                }
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }).start(); // ¡Crucial! Arranca el hilo en segundo plano de forma asíncrona
            }
            
            server.close();
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Valida si la matrícula cumple con el formato exigido por el examen
     */
    public static boolean validarMatricula(String matricula) {
        if (matricula == null) {
            return false;
        }
        // Guardamos el patrón de la Expresión Regular (4 números y 3 letras válidas)
        String patron = "^[0-9]{4}[BCDFGHJKLMNPQRSTVWXYZ]{3}$";
        
        // matches() devuelve true si el texto encaja perfectamente con el patrón regex
        return matricula.matches(patron);
    }
}