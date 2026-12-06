package ejercicio2_TCP;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Server {
	public static void main(String[] args) {

		try {
			ServerSocket ss = new ServerSocket(8100);
			while (true) {
				Socket sck = ss.accept();
				protocolo(sck);
				sck.close();
			}

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public static void protocolo(Socket sck) {
		String formato="";
		try {
			// 1 - Reçibir format0
			InputStream is = sck.getInputStream();
			InputStreamReader isr = new InputStreamReader(is);
			BufferedReader buf = new BufferedReader(isr);
			formato = buf.readLine();
			// 2 - Validar format0
			String formatted_date = new SimpleDateFormat(formato).format(new Date());
			// 3 - Envi4r Fech4
			OutputStream os = sck.getOutputStream();
			OutputStreamWriter osr = new OutputStreamWriter(os);
			BufferedWriter bufw = new BufferedWriter(osr);
			bufw.write(formatted_date);
			bufw.flush();

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalArgumentException ie) {
			// TODO Auto-generated catch block
			try {
				OutputStream os = sck.getOutputStream();
				OutputStreamWriter osr = new OutputStreamWriter(os);
				BufferedWriter bufw = new BufferedWriter(osr);
				bufw.write("ERR:"+formato);
				bufw.flush();
			} catch (Exception e) {
				// TODO: handle exception
			}

		}

	}
} 
