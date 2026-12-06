package ies.piobaroja.dam2.accesoadatos.mensajeria.modelo;

import java.io.Serializable;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlRootElement(name="mensajero")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(propOrder= {"nombre","sueldo","numMaxEnvios","libre"})
public class Mensajero implements Serializable{
	private static final long serialVersionUID = 1L;
	@XmlAttribute(required=true)
	private int codigo;
	private static int contador=1;
	private String nombre;
	private double sueldo;
	private boolean libre;
	@XmlElement(name="envios")
	private int numMaxEnvios;
	
	public Mensajero() {
		
	}
	
	public Mensajero(String nombre, double sueldo) {
		this.nombre = nombre;
		this.sueldo = sueldo;
		codigo=contador++;
		libre=true;
		numMaxEnvios=0;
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
