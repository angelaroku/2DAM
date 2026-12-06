package RA1_procesos;

import java.io.IOException;

public class ejercicio1 {
	public static void main(String[] args) {
		
		//para cpnttrolar la entrada
		if(args.length!=1) {
			System.out.println("");
			return;
			
		}
		
		
		//args[] en run configuration
		ProcessBuilder pb = new ProcessBuilder("ls", args[0]);
		
		//para sacar su salida
		pb.inheritIO();
		//tambien se puede con input stream
		//
		try {
			//para ejecuytarlo
			Process p = pb.start();
			
			//de potra manerapara sacar su salida
			// InputStream is = p.getInputStream();
			
			
			p.waitFor();
			
			
			
		} catch (IOException e) {
			
			e.printStackTrace();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	}
}
