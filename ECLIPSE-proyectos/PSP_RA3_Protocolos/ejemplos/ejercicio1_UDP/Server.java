package ejercicio1_UDP;



import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.text.SimpleDateFormat;
import 
java.util.Date
;

public class Server {

	private static final int PORT = 8100;
	
	public static void main(String[] args) {
		
		try {
			
			DatagramSocket ds = new DatagramSocket(PORT);
			while (true) {
				protocol(ds);
			}
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static void protocol(DatagramSocket ds) throws IOException {
		byte[] format_buffer = new byte[16];
		DatagramPacket format_packet = new DatagramPacket(format_buffer, format_buffer.length);
		String format = null;
		
		try {
			
			ds.receive(format_packet);
			
			format = new String(format_buffer).trim();
			String formatted_date = new SimpleDateFormat(format).format(new Date());
			System.out.println(formatted_date);
			
			DatagramPacket response_packet = new DatagramPacket(formatted_date.getBytes(), formatted_date.length());
			response_packet.setSocketAddress(new InetSocketAddress("localhost", format_packet.getPort()));
			ds.send(response_packet);
			
		} catch (IllegalArgumentException e) {
			
			String error_message = "ERR"+ format;
			DatagramPacket error_packet = new DatagramPacket(error_message.getBytes(), error_message.length());
			error_packet.setSocketAddress(new InetSocketAddress("localhost", format_packet.getPort()));
			ds.send(error_packet);
			
		}

	}
	
} 