package ies.piobaroja.dam2.accesoadatos.mensajeria.modelo;

import java.util.ArrayList;
import java.util.List;



public class Mensajero {
	private int codigo;
	private static int contador=1;
	private String nombre;
	private double sueldo;
	private boolean libre;
	private int numMaxEnvios;
	
	private List<Envio> envios;
	
	public Mensajero() {
		envios=new ArrayList<>();
	}
	
	public Mensajero(String nombre, double sueldo) {
		this.nombre = nombre;
		this.sueldo = sueldo;
//		codigo=contador++;
//		libre=true;
//		numMaxEnvios=0;
		envios=new ArrayList<>();
	}
	
	public Mensajero(int codigo,
			String nombre, double sueldo) {
		this.codigo=codigo;
		this.nombre=nombre;
		this.sueldo=sueldo;
	}
	
	public void addEnvio(Envio e) {
		envios.add(e);
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getSueldo() {
		return sueldo;
	}

	public void setSueldo(double sueldo) {
		this.sueldo = sueldo;
	}

	public boolean isLibre() {
		return libre;
	}

	public void setLibre(boolean libre) {
		this.libre = libre;
	}

	public int getNumMaxEnvios() {
		return numMaxEnvios;
	}

	public void setNumMaxEnvios(int numMaxEnvios) {
		this.numMaxEnvios = numMaxEnvios;
	}

	public int getCodigo() {
		return codigo;
	}

	@Override
	public String toString() {
		return "Mensajero [codigo=" + codigo + ", nombre=" + nombre + ", sueldo=" + sueldo + ", libre=" + libre
				+ ", numMaxEnvios=" + numMaxEnvios + "]";
	}
	
	
	
	
	
	
	

}
