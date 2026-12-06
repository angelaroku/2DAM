package saludosTCP;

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
			Socket socket=server.accept();
			System.out.println("Peticion con puerto origen "+socket.getPort());

			try (InputStream is=socket.getInputStream();
					InputStreamReader isr=new InputStreamReader(is);
					BufferedReader bf=new BufferedReader(isr);
					OutputStream os=socket.getOutputStream();
					OutputStreamWriter osw=new OutputStreamWriter(os);
					BufferedWriter bw=new BufferedWriter(osw);) {
					
					String nombre=bf.readLine();
					String saludo="Hola "+nombre+" !!!!";
					System.out.println("Mandando saludo: "+saludo);
					bw.write(saludo);
					bw.newLine();
					bw.flush();
					//socket.close();
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
