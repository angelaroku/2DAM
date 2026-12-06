package saludo;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.Scanner;

public class UDPCliente {
	
	public static void main(String[] args) {
		try {
			DatagramSocket ds=new DatagramSocket();
			System.out.println("Puerto origen:"+ds.getLocalPort());
			Scanner sc=new Scanner(System.in);
			System.out.println("¿Cual es tu nombre?");
			String nombre=sc.next();
			// Protocolo 1: Envio nombre
			DatagramPacket dp=new DatagramPacket(nombre.getBytes(), nombre.length());
			dp.setAddress(InetAddress.getByName("localhost"));
			dp.setPort(5555);
			ds.send(dp);
			// Protocolo: 2 Espero saludo
			byte[] saludo=new byte[1024];
			DatagramPacket respuesta=new DatagramPacket(saludo,saludo.length);
			ds.receive(respuesta);
			System.out.println(new String(saludo).trim());
			sc.close();
			
		} catch (SocketException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
