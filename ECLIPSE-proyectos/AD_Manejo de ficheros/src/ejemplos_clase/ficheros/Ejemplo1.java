package ejemplos_clase.ficheros;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Ejemplo1 {

	public static void main(String[] args) {
		Path p=Paths.get("/home/programacion","entrada.txt");
		try {
			BufferedReader fr=Files.newBufferedReader(p);
			int caracter;
			while((caracter=fr.read())!=-1 ) {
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
