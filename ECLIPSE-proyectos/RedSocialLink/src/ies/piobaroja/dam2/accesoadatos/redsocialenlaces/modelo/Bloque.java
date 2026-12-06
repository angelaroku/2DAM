package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo;

import java.util.ArrayList;

public class Bloque {

	private String nombreBloque;
	private ArrayList<String> enlaces;
	

	public Bloque(String nombreBloque, ArrayList<String> enlaces) {
		this.nombreBloque = nombreBloque;
		this.enlaces = enlaces;
	}


	public String getNombreBloque() {
		return nombreBloque;
	}


	public void setNombreBloque(String nombreBloque) {
		this.nombreBloque = nombreBloque;
	}


	public ArrayList<String> getEnlaces() {
		return enlaces;
	}


	public void setEnlaces(ArrayList<String> enlaces) {
		this.enlaces = enlaces;
	}
	
	
	

}
