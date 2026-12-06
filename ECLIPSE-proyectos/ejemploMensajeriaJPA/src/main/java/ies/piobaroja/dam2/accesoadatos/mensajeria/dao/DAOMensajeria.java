package ies.piobaroja.dam2.accesoadatos.mensajeria.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import ies.piobaroja.dam2.accesoadatos.mensajeria.modelo.Carta;
import ies.piobaroja.dam2.accesoadatos.mensajeria.modelo.Envio;
import ies.piobaroja.dam2.accesoadatos.mensajeria.modelo.Mensajero;
import ies.piobaroja.dam2.accesoadatos.mensajeria.modelo.Paquete;
import ies.piobaroja.dam2.accesoadatos.mensajeria.modelo.TipoEstado;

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
	
	public boolean altaCarta(String fecha, String origen, String destino, double precio) {
		System.out.println("Dao: Alta carta");
		Envio e=new Carta(fecha,origen,destino, TipoEstado.EN_ESPERA,precio);
		EntityTransaction et=em.getTransaction();
		et.begin();
		em.persist(e);
		et.commit();
		return true;
	}
	
	public boolean altaPaquete(String fecha, String origen, String destino, double peso, double precioKilo) {
		System.out.println("Dao: Alta paquete");
		Envio e=new Paquete(fecha,origen,destino, TipoEstado.EN_ESPERA,peso,precioKilo);
		EntityTransaction et=em.getTransaction();
		et.begin();
		em.persist(e);
		et.commit();

		return true;
	}
	
	public boolean asignarEnvio(int codigoE, int codigoM) {
		Envio e=em.find(Envio.class, codigoE);
		Mensajero m=em.find(Mensajero.class, codigoM);
		EntityTransaction et=em.getTransaction();
		et.begin();
		e.setMensajero(m);
		e.setTipoEstadoEnvio(TipoEstado.ASIGNADO);
		m.addEnvio(e);
		et.commit();
		return true;
	}
	
	public String[][] consultarCartas(int tipo) {
		System.out.println("Consulta de cartas");
		String jpql="Select c from Carta c where TipoEstadoEnvio=:tipo";
		Query query=em.createQuery(jpql);
		query.setParameter("tipo", 
				tipo==0?TipoEstado.EN_ESPERA:(tipo==1?TipoEstado.ASIGNADO:
					TipoEstado.ENTREGADO));
		List<Carta> cartas=query.getResultList();
		System.out.println("Tamano: "+cartas.size());
		String[][] cartasTabla=new String[cartas.size()][5];
		for (int i=0; i <cartas.size(); i++) {
			cartasTabla[i][0]=String.valueOf(cartas.get(i).getCodigo());
			cartasTabla[i][1]=cartas.get(i).getFecha();
			cartasTabla[i][2]=cartas.get(i).getDireccionOrigen();
			cartasTabla[i][3]=cartas.get(i).getDireccionDestino();
			cartasTabla[i][4]=String.valueOf(cartas.get(i).getPrecio());
		}
		
		
		return cartasTabla;
	}
	
	public String[][] consultarPaquetes(int tipo) {
		System.out.println("Consulta paquetes");
		String jpql="Select c from Paquete c where TipoEstadoEnvio=:tipo";
		Query query=em.createQuery(jpql);
		query.setParameter("tipo", 
				tipo==0?TipoEstado.EN_ESPERA:(tipo==1?TipoEstado.ASIGNADO:
					TipoEstado.ENTREGADO));
		List<Paquete> paquetes=query.getResultList();
		String[][] paquetesTabla=new String[paquetes.size()][6];
		for (int i=0; i <paquetes.size(); i++) {
			paquetesTabla[i][0]=String.valueOf(paquetes.get(i).getCodigo());
			paquetesTabla[i][1]=paquetes.get(i).getFecha();
			paquetesTabla[i][2]=paquetes.get(i).getDireccionOrigen();
			paquetesTabla[i][3]=paquetes.get(i).getDireccionDestino();
			paquetesTabla[i][4]=String.valueOf(paquetes.get(i).getPeso());
			paquetesTabla[i][5]=String.valueOf(paquetes.get(i).getPrecioKilo());
		}
		return paquetesTabla;


	}

}
