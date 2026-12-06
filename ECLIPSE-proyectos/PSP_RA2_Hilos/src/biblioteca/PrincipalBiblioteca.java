package biblioteca;

public class PrincipalBiblioteca {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ControlBiblioteca biblioteca = new ControlBiblioteca();

        // 3 Alumnos, cada uno pide un máximo de 2 libros
        Alumno a1 = new Alumno("Alumno 1", biblioteca, 2);
        Alumno a2 = new Alumno("Alumno 2", biblioteca, 2);
        Alumno a3 = new Alumno("Alumno 3", biblioteca, 2);

        a1.start();
        a2.start();
        a3.start();
	}

}
