package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo;

import java.util.ArrayList;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;


@Entity
public class Carpeta {
	@Id
	@Column(unique=true)
	private String nombreCarpeta;
	@Column
	private TipoColor colorCarpeta;
	@OneToMany
	private ArrayList<Bloque> bloques;
	
	//Para hacer una carpeta sin color --> color predeterminado gris por ejemplo
	public Carpeta(String nombreCarpeta) {
		this.nombreCarpeta = nombreCarpeta;
		
	}

	//Para hacer una carpeta con color A ELEGIR
	public Carpeta(String nombreCarpeta, TipoColor colorCarpeta) {
		this.nombreCarpeta = nombreCarpeta;
		this.colorCarpeta = colorCarpeta;
		
	}

	//Para hacer CREAR y CONTENER bloques desde dentro de una carpeta ya existente
	public Carpeta(String nombreCarpeta, TipoColor colorCarpeta, ArrayList<Bloque> bloques) {
		this.nombreCarpeta = nombreCarpeta;
		this.colorCarpeta = colorCarpeta;
		this.setBloques(bloques);
		
	}
	
	
	//METODOS RELEVANTES
	public void crearBloqueDesdeCarpeta(Bloque b) {
		bloques.add(b);
	}

	//GETTER Y SETTERS DE LOS ATRIBUTOS DE CARPETA
	public String getNombreCarpeta() {
		return nombreCarpeta;
	}
	
	public void setNombreCarpeta(String nombreCarpeta) {
		this.nombreCarpeta = nombreCarpeta;
	}
	public TipoColor getColorCarpeta() {
		return colorCarpeta;
	}
	public void setColorCarpeta(TipoColor colorCarpeta) {
		this.colorCarpeta = colorCarpeta;
	}

	public ArrayList<Bloque> getBloques() {
		return bloques;
	}

	public void setBloques(ArrayList<Bloque> bloques) {
		this.bloques = bloques;
	}
	
}
