package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo;

import java.util.ArrayList;

public class Mapa {
	private String nombreMapa;
	private int numeroSecciones;
	private int numeroUniones;
	private String cuadroTexto;
	private ArrayList<Bloque> nombreBloque;
	
	/*Constructor solo con nombre Mapa, 
	unico elemento obligatorio para crear un nuevo Mapa*/
	
	public Mapa(String nombreMapa) {
		super();
		this.nombreMapa = nombreMapa;
	}

	/* Get y sets privados para los elementos necesarios para una vez creado,
	 * poder construir un mapa. Solo para usar dentro de Mapa. */
	
	private int getNumeroSecciones() {
		return numeroSecciones;
	}

	private void setNumeroSecciones(int numeroSecciones) {
		this.numeroSecciones = numeroSecciones;
	}

	private int getNumeroUniones() {
		return numeroUniones;
	}

	private void setNumeroUniones(int numeroUniones) {
		this.numeroUniones = numeroUniones;
	}

	private String getCuadroTexto() {
		return cuadroTexto;
	}
	
	private void setCuadroTexto(String cuadroTexto) {
		this.cuadroTexto = cuadroTexto;
	}

	private ArrayList<Bloque> getNombreBloque() {
		return nombreBloque;
	}

	private void setNombreBloque(ArrayList<Bloque> nombreBloque) {
		this.nombreBloque = nombreBloque;
	}


	/* Get y sets publicos, para editar mapas desde dentro o fuera de un mapa*/
	
	public String getNombreMapa() {
		return nombreMapa;
	}


	public void setNombreMapa(String nombreMapa) {
		this.nombreMapa = nombreMapa;
	}
	
	
	
	
}
