package ejercicio1_UDP;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.util.Scanner;

public class Client {

	public static final int SERVER_PORT = 8100;
	
	public static void main(String[] args) {
		
		try {
			DatagramSocket ds = new DatagramSocket();
			Scanner sc = new Scanner(System.in);
			String formato = "";
			
			while ((formato = sc.nextLine()) != "") {
				protocol(ds, formato);
			}
		
			sc.close();
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static void protocol(DatagramSocket ds, String formato) throws IOException {
		DatagramPacket format_packet = new DatagramPacket(formato.getBytes(), formato.length());
		format_packet.setSocketAddress(new InetSocketAddress("localhost", SERVER_PORT));
		ds.send(format_packet);
		
		byte[] formatted_date_bytes = new byte[16];
		DatagramPacket formatted_date_packet = new DatagramPacket(formatted_date_bytes, formatted_date_bytes.length);
		ds.receive(formatted_date_packet);
		
		System.out.println(new String(formatted_date_bytes));
	}
	
} 
