package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo;

import java.util.ArrayList;

public class Bloque {

	private String nombreBloque;
	private ArrayList<String> enlaces;
	

	public Bloque(String nombreBloque, ArrayList<String> enlaces) {
		super();
		this.nombreBloque = nombreBloque;
		this.enlaces = enlaces;
	}
	
	
	private String getNombreBloque() {
		return nombreBloque;
	}
	private void setNombreBloque(String nombreBloque) {
		this.nombreBloque = nombreBloque;
	}
	private ArrayList<String> getEnlaces() {
		return enlaces;
	}
	private void setEnlaces(ArrayList<String> enlaces) {
		this.enlaces = enlaces;
	}
	

}
