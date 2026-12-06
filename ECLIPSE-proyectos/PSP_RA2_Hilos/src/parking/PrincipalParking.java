package parking;

public class PrincipalParking {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ControlParking parking = new ControlParking();

        // Creamos y lanzamos hilos mezclados
        new Vehiculo("Coche-AAA", parking, false).start();
        new Vehiculo("Camión-BBB", parking, true).start();
        new Vehiculo("Coche-CCC", parking, false).start();
        new Vehiculo("Camión-DDD", parking, true).start();
	}

}
