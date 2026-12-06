package ejemplo2;


public class PrincipalParking {
    public static void main(String[] args) {
        // Instanciamos el parking como un array directamente en el main
        boolean[] parkingPlazas = new boolean[10]; // 10 plazas de la 0 a la 9 (todas false al empezar)

        // Creamos y lanzamos los hilos pasándoles el array común
        new Coche("Coche-111", parkingPlazas).start();
        new Camion("Camion-AAA", parkingPlazas).start();
        new Coche("Coche-222", parkingPlazas).start();
        new Camion("Camion-BBB", parkingPlazas).start();
    }
}

