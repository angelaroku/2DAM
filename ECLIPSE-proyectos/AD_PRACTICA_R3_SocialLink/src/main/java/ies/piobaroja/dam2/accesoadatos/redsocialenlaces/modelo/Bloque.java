package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo;

import java.util.ArrayList;

import javax.persistence.Column;
import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Bloque {

	@Id
	@Column(unique=true)
	private String nombreBloque;
	@ElementCollection
	private ArrayList<String> enlaces;
	

	public Bloque(String nombreBloque, ArrayList<String> enlaces) {
		this.nombreBloque = nombreBloque;
		this.enlaces = enlaces;
	}

	
	//GETTER Y SETTERS DE LOS ATRIBUTOS DE Bloque
	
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
