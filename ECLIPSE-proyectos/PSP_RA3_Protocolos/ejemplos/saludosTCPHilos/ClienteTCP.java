package saludosTCPHilos;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.Scanner;

public class ClienteTCP {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
			
		try(Socket socket=new Socket("localhost",8888);
			OutputStream os=socket.getOutputStream();
			OutputStreamWriter osw=new OutputStreamWriter(os);				
			BufferedWriter bw=new BufferedWriter(osw);
					InputStream is=socket.getInputStream();
					InputStreamReader isr=new InputStreamReader(is);
					BufferedReader bf=new BufferedReader(isr);)  {
			System.out.println("Dame tu nombre:");
			String nombre=sc.next();
			bw.write(nombre);
			bw.newLine();
			bw.flush();
			String respuesta="";
			respuesta=bf.readLine();
			System.out.println(respuesta);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
