package ies.piobaroja.dam2.accesoadatos.mensajeria.dao;

import ies.piobaroja.dam2.accesoadatos.mensajeria.modelo.Mensajeria;
import ies.piobaroja.dam2.accesoadatos.mensajeria.modelo.Mensajero;

public class DAOMensajeria {
	
	private static DAOMensajeria instancia=null;
	
	private Mensajeria mensajeria;
	
	private DAOMensajeria() {
		mensajeria=new Mensajeria();
	}
	
	public static DAOMensajeria getInstancia() {
		if (instancia==null) {
			instancia=new DAOMensajeria();
		}
		return instancia;
	}
	
	public void altaMensajero(String nombre, double sueldo) {
		Mensajero m=new Mensajero(nombre,sueldo);
		mensajeria.altaMensajero(m);
	}
	
	public Mensajero consultaMensajero(int codigo) {
		return mensajeria.consultaMensajero(codigo);
	}

}
