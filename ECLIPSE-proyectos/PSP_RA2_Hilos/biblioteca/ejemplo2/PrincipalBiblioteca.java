package ejemplo2;

public class PrincipalBiblioteca {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        // 3 Alumnos que se quedan en un bucle infinito de ir a la biblioteca
        new Alumno("Alumno 1", biblioteca, 2).start();
        new Alumno("Alumno 2", biblioteca, 2).start();
        new Alumno("Alumno 3", biblioteca, 2).start();
    }
}