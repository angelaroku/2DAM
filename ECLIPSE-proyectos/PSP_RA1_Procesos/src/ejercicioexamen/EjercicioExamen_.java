package ejercicioexamen;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.ProcessBuilder.Redirect;

public class EjercicioExamen_ {
	public static void main(String[] args) {
		ProcessBuilder pb = new ProcessBuilder("sort");
		pb.redirectInput(Redirect.INHERIT);
		pb.redirectOutput(new File(args[0]));
		
		
		try {
			Process p= pb.start();	
			try(BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))){
				
				char elemento = (char) br.read();
				String comando = br.readLine();
				boolean escomando= false;
				String fin="FIN";
				
				if(elemento == elemento.endsWith(System.lineSeparator()) {
					comando = comando.substring(0, comando.length()-1);
					escomando= true;
					while(comando != fin) {
						p.destroy();
					}
					
				}else {
					escomando = false;
					}
				}
			p.waitFor();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch bloc
				e.printStackTrace();
			}
					
		}catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
}

