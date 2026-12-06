package proyecto_taller.modelo;

import java.util.ArrayList;

public class MenuTallerMecanico {
	
	private ArrayList<Vehiculo> vehiculos;
	private ArrayList<Mecanico> mecanicos;
	private ArrayList<Averia> averias;
	private  ArrayList<Fichero> ficheros;
	private ArrayList<Gestion> gestiones;
	
	public MenuTallerMecanico() {
		vehiculos = new ArrayList<>();
		mecanicos = new ArrayList<>();
		averias = new ArrayList<>();
		
		ficheros = new ArrayList<>();
		gestiones = new ArrayList<>();
	}
	
	// metodos CREAR , ELIMINAR, MODIFICAR , CONSULTAR para cada elemento
	//Ficheros  => metodos EXPORTAR, IMPORTAR
	//Gestiones  =>  metodos RECEPCION_VEHICULO
	// 					 =>  TERMINACION_REPARACION;
	// 					 =>  ENTREGA_VEHICULOS_REPARADOS;


	
}
