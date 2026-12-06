package server_colecta;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.Random;

public class RecolectorConsumidor implements Runnable {

	private Colecta colecta;
	private String nombre;
	private Socket socket;

	public RecolectorConsumidor(Colecta colecta,  Socket socket) {
		this.colecta = colecta;
		this.socket = socket;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		protocolo();

	}
	
	private void protocolo() {
		try {
			String nombre;
			int tipo;
			try (BufferedReader bf = new BufferedReader(new InputStreamReader(socket.getInputStream()));
					BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()))) {
				//1-Leer nombre
				nombre = bf.readLine();
				System.out.println("Nombre recibido:" + nombre);
				//2-Leer tipo
				String tipoS = bf.readLine();
				System.out.println("Tipo:" + tipoS);
				tipo = Integer.valueOf(tipoS);
				System.out.println("Tipo:" + tipo);
				int tiempo = (new Random()).nextInt(191) + 10;
				Thread.sleep(tiempo);
				
				//3-Leer cantidda
				int cantidad;
				// BR DEVUELVE ASCCI
				// IS ASCI
				cantidad = Integer.valueOf(bf.readLine());
				if (tipo==1) {
					colecta.addCantidad(cantidad);
				}
				else {
					colecta.sustraerCantidad(cantidad);
				}
				//4-Mando mensajero
				String mensaje = "Nombre: " + nombre + 
						(tipo==1?"recibe : ":" consume:")+  cantidad ;
				System.out.println("mensaje");
				System.out.println("Cantidad total es:"+colecta.getCantidad());
				bw.write(mensaje);
				bw.newLine();
				bw.flush();

			} catch (NumberFormatException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

} 