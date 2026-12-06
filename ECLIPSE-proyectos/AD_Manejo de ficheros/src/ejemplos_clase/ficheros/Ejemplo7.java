package ejemplos_clase.ficheros;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class Ejemplo7 {
	
	public static void main(String[] args) {
		ArrayList<Alumno> alumnos=new ArrayList<>();
		alumnos.add(new Alumno("Juan Luis",19, "DAM2"));
		alumnos.add(new Alumno("Pedro",24,"ASIR DUAL"));
		
		File file=new File("/home/programacion","alumnos.obj");
		try(FileOutputStream fis=new FileOutputStream(file);
				ObjectOutputStream ois=new ObjectOutputStream(fis);				
				) {
			ois.writeObject(alumnos);
			
		}  catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
