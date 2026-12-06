package ejemplos_clase.ficheros;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Ejemplo3 {
	public static void main(String[] args) {
		File file=new File("/home/programacion","entrada.txt");
		if (!file.exists()) {
			System.out.println("Fichero no existe");
			return;
		}
		System.out.println("Fichero "+file.getPath());
		try (FileReader fr=new FileReader(file);
				BufferedReader br=new BufferedReader(fr);) {
				String linea;
			while((linea=br.readLine())!=null ) {
				System.out.println(linea);
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
