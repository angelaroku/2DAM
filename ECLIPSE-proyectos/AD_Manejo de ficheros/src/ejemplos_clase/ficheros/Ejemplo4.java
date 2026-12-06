package ejemplos_clase.ficheros;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Ejemplo4 {
	
	public static void main(String[] args) {
		File file=new File("/home/programacion","salida.txt");
		try( FileWriter fw=new FileWriter(file);
				BufferedWriter bw=new BufferedWriter(fw);
				) 
		{
			String linea="";
			Scanner sc=new Scanner(System.in);
			while ( !(linea=sc.nextLine()).equals("FIN")) {
				bw.write(linea);
				bw.newLine();
		//		bw.flush();
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
