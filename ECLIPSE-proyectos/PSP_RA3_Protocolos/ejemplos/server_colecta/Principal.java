package server_colecta;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class Principal {
	private static final int PUERTO = 9000;

	public static void main(String[] args) {

		Colecta colecta = new Colecta();
		try {
			ServerSocket s = new ServerSocket(PUERTO);
			while (true) {
				Socket socket = s.accept();
				Thread recolectorHilo = new Thread(new RecolectorConsumidor(colecta, socket));
				recolectorHilo.start();
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

	}
} 
