package ies.piobaroja.dam2.accesoadatos.mensajeria.modelo;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

import org.hibernate.annotations.ColumnDefault;


@Entity
public class Mensajero {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int codigo;
	private static int contador=1;
	@Column(nullable=false)
	private String nombre;
	@Column(nullable=false)
	private double sueldo;
	@ColumnDefault("1")
	private boolean libre;
	@ColumnDefault("0")
	private int numMaxEnvios;
	
	@OneToMany(mappedBy="mensajero")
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
