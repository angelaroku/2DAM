package ejercicio2_TCP;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Client {
	
	public static final int SERVER_PORT = 8100;
	
	public static void main(String[] args) {
		try {
			Socket ss = new Socket("localhost", SERVER_PORT);
			String fecha=protocolo(ss);
			System.out.println(fecha);			
			ss.close();
			
		} catch (UnknownHostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static String protocolo(Socket ss) {
		// 1 - Enviar formato
		Scanner sc = new Scanner(System.in);
		String formato = sc.next();
		String fecha="";
		
		OutputStream os;
		try {
			os = ss.getOutputStream();
			BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(os));			
			bw.write(formato);
			bw.newLine();
			bw.flush();
			
			// 2 - Recibir hora
			
			InputStream is = ss.getInputStream();
			BufferedReader br = new BufferedReader(new InputStreamReader(is));
			fecha = br.readLine();
					
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return fecha;


	}
} 

