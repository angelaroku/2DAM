package ejemplos_clase.ficheros;

import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Ejemplo5 {
	
	public static void main(String[] args) {
		File file=new File("/home/programacion","salida.bin");
		try( FileOutputStream fw=new FileOutputStream(file);
				BufferedOutputStream bw=new BufferedOutputStream(fw);
				) 
		{
			String linea="";
			Scanner sc=new Scanner(System.in);
			while ( !(linea=sc.nextLine()).equals("FIN")) {
				bw.write(linea.getBytes());
				bw.flush();
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
