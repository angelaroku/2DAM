package ies.piobaroja.dam2.accesoadatos.mensajeria.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import ies.piobaroja.dam2.accesoadatos.mensajeria.modelo.Mensajero;

public class DAOMensajeria {
	
	private static DAOMensajeria instancia=null;
	
	private EntityManager em;
	
	private DAOMensajeria() {
		EntityManagerFactory emf;
		emf=Persistence.createEntityManagerFactory("Mensajeria");
		em=emf.createEntityManager();
	}
	
	public static DAOMensajeria getInstancia() {
		if (instancia==null) {
			instancia=new DAOMensajeria();
		}
		return instancia;
	}
	
	public void altaMensajero(String nombre, double sueldo) {
		EntityTransaction et=em.getTransaction();
		et.begin();
		Mensajero m=new Mensajero(nombre,sueldo);
		em.persist(m);
		et.commit();
		
	}
	
	public Mensajero consultaMensajero(int codigo) {
		Mensajero mensajero=em.find( Mensajero.class,codigo);
		return mensajero;
	}
	
	public boolean bajaMensajero(int codigo) {
		Mensajero mensajero=em.find( Mensajero.class,codigo);
		if (mensajero!=null) {
			EntityTransaction et=em.getTransaction();
			et.begin();
			em.remove(mensajero);
			et.commit();
			return true;
		}
		else {
			return false;
		}
	}
	
	public boolean modificarMensajero(int codigo, String nombre, double sueldo) {
		Mensajero mensajero=em.find( Mensajero.class,codigo);
		if (mensajero!=null) {
			EntityTransaction et=em.getTransaction();
			et.begin();
			mensajero.setNombre(nombre);
			mensajero.setSueldo(sueldo);
			et.commit();
			return true;
		}
		return false;
	}

}
