package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo;

import java.util.ArrayList;

public class Mapa {
	private String nombreMapa;
	private boolean seccionesMapa;
	private boolean unionesMapa;
	private String cuadroTexto;
	
	private ArrayList<Bloque> bloquesMapas;

	//constructores (uno vacío para poderlo usar en el mvc.DAO)
	
	public Mapa() {		
	}
	public Mapa(String nombreMapa, boolean seccionesMapa, 
			boolean unionesMapa) {
		super();
		this.nombreMapa = nombreMapa;
		this.seccionesMapa = seccionesMapa;
		this.unionesMapa = unionesMapa;
	}

	public String getNombreMapa() {
		return nombreMapa;
	}

	public void setNombreMapa(String nombreMapa) {
		this.nombreMapa = nombreMapa;
	}

	public boolean isSeccionesMapa() {
		return seccionesMapa;
	}

	public void setSeccionesMapa(boolean seccionesMapa) {
		this.seccionesMapa = seccionesMapa;
	}

	public boolean isUnionesMapa() {
		return unionesMapa;
	}

	public void setUnionesMapa(boolean unionesMapa) {
		this.unionesMapa = unionesMapa;
	}

	public String getCuadroTexto() {
		return cuadroTexto;
	}

	public void setCuadroTexto(String cuadroTexto) {
		this.cuadroTexto = cuadroTexto;
	}

	public ArrayList<Bloque> getBloquesMapas() {
		return bloquesMapas;
	}

	public void setBloquesMapas(ArrayList<Bloque> bloquesMapas) {
		this.bloquesMapas = bloquesMapas;
	}
	
}
