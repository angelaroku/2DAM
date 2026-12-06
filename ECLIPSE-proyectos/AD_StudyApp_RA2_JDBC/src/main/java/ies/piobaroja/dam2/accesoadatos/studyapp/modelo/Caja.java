package ies.piobaroja.dam2.accesoadatos.studyapp.modelo;

import java.util.ArrayList;

public class Caja {
	private int numCaja;
	private int frecuencia;
	private ArrayList<Ficha> fichas;

	public Caja(int numCaja, int frecuencia, ArrayList<Ficha> fichas) {
		this.numCaja = numCaja;
		this.frecuencia = frecuencia;
		this.fichas = fichas;
	}
	
	public int getNumCaja() {
		return numCaja;
	}

	public void setNumCaja(int numCaja) {
		this.numCaja = numCaja;
	}

	public int getFrecuencia() {
		return frecuencia;
	}

	public void setFrecuencia(int frecuencia) {
		this.frecuencia = frecuencia;
	}

	public ArrayList<Ficha> getFichas() {
		return fichas;
	}

	public void setFichas(ArrayList<Ficha> fichas) {
		this.fichas = fichas;
	}	
	
}
