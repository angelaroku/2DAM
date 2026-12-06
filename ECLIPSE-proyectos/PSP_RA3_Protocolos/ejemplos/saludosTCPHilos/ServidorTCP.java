package saludosTCPHilos;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorTCP {
	
	public static void main(String[] args) {
		try {
			ServerSocket server = new ServerSocket(8888);
			System.out.println("Servidor escuchando");
			while (true) {
				Socket socket=server.accept();
				System.out.println("Peticion con puerto origen "+socket.getPort());
				Thread peticion=new Thread(new Saludo(socket));
				peticion.start();			
			}
			

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
