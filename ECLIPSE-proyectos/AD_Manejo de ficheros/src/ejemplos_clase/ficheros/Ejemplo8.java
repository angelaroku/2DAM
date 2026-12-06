package ejemplos_clase.ficheros;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class Ejemplo8 {
	
	public static void main(String[] args) {
		ArrayList<Alumno> alumnos=new ArrayList<>();
		
		File file=new File("/home/programacion","alumnos.obj");
		try(FileInputStream fis=new FileInputStream(file);
				ObjectInputStream ois=new ObjectInputStream(fis);				
				) {
			alumnos=(ArrayList<Alumno>)ois.readObject();
			for (Alumno a: alumnos)
				System.out.println(a);
			
		}  catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
