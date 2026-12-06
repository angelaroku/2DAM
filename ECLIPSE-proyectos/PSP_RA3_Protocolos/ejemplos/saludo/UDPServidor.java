package saludo;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

public class UDPServidor {
		
	public static void main(String[] args) {
		try {
			DatagramSocket ds=new DatagramSocket(5555);
			byte[] mensaje=new byte[1024];
			// Protocolo: 1 Eseperar nombre
			DatagramPacket dp=new DatagramPacket(mensaje, mensaje.length);
			System.out.println("Servidor escuchando peticiones");
			ds.receive(dp);
			System.out.println("Mensaje recibido: "+new String(mensaje).trim()+
					" del puerto origen "+dp.getPort());
			String saludo="Hola "+new String(mensaje).trim()+"!!!";
			// Protocolo: 1 Mandar saludo 
			DatagramPacket respuestaDP=new DatagramPacket(saludo.getBytes(),saludo.length());
			respuestaDP.setPort(dp.getPort());
			respuestaDP.setAddress(InetAddress.getLocalHost());
			ds.send(respuestaDP);
			
		} catch (SocketException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
