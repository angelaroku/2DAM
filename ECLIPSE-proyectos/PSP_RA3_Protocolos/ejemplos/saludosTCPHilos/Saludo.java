package saludosTCPHilos;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.Socket;

public class Saludo  implements Runnable{
	
	private Socket socket;
	
	public Saludo(Socket socket) {
		this.socket=socket;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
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
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		
	}

}
