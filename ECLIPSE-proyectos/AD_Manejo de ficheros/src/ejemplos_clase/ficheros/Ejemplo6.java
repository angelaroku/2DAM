package ejemplos_clase.ficheros;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Ejemplo6 {
	public static void main(String[] args) {
		File file=new File("/home/programacion","salida.bin");
		if (!file.exists()) {
			System.out.println("Fichero no existe");
			return;
		}
		System.out.println("Fichero "+file.getPath());
		try (FileInputStream fr=new FileInputStream(file);
				BufferedInputStream br=new BufferedInputStream(fr);) {
				int caracter;
				while( (caracter=br.read())!=-1 ) {
				System.out.print((char)caracter);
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
