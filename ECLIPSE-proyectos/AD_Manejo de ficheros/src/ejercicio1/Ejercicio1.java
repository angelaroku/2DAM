package ejercicio1;

import java.io.File;
import java.text.SimpleDateFormat;

public class Ejercicio1 {
	public static void main(String[] args) {
		if (args.length !=0) {
			for(int i = 0; i < args.length; i++) {
				try {
					propiedades(args[i]);
				} catch (Exception e) {
					// TODO: handle exception
					System.out.println("Error" + e.getMessage());
				}
			}
		}
	}

	public static void propiedades(String nomFich) throws ExceptionFicheroNoExiste {
		File f = new File(nomFich);

		if (!f.exists()) {
			throw new ExceptionFicheroNoExiste();
		}
		if (f.isFile()) {
			System.out.println("Es un fichero Ordinario");
			System.out.println("Nombre:" + f.getName());
			System.out.println("Ruta absoluta:" + f.getAbsolutePath());
			System.out.println("Ruta:" + f.getPath());
			System.out.println("¿Se puede leer?" + f.canRead());
			System.out.println("¿Se puede escribir?" + f.canWrite());
			System.out.println("Longitud:" + f.length());
			System.out.println("Última fecha de modificación:" + f.lastModified());
			
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH🇲🇲ss");
	        System.out.println("Última modificación: " + sdf.format(f.lastModified()));
	        
		} else if (f.isDirectory()) {
			System.out.println("Es un directorio");
			String[] lista = f.list();
			if (lista != null && lista.length > 0) {
				for (int i = 0; i < lista.length; i++) {
					System.out.println(lista[i]);
				}
			} else {
				System.out.println("Directorio vacio");
			}
		}
	}

}
