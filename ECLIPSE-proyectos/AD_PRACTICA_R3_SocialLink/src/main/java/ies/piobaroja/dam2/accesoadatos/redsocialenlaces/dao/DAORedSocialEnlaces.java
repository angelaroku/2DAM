package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.BibliotecaPropia;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.Bloque;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.Carpeta;

public class DAORedSocialEnlaces {
	private static DAORedSocialEnlaces instancia = null;
	private BibliotecaPropia bibliotecaPropia;
	private static final String PERSISTENCE_UNIT_NAME = "SocialLink_BibliotecaPropia";
	private EntityManagerFactory emf;

	// constructores DAO
	private DAORedSocialEnlaces() {
		emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME);
	}

	public static DAORedSocialEnlaces getInstancia() {
		if (instancia == null) {
			instancia = new DAORedSocialEnlaces();
		}
		return instancia;
	}

	private EntityManager getEntityManager() {
		return emf.createEntityManager();
	}
	// Metodos CRUD llamados desde biblio propia y conectado a todo

	public Bloque consultarBloqueDao(String nombreBloque) {
		EntityManager em = getEntityManager();
		try {
			return em.find(Bloque.class, nombreBloque);
		} finally {
			em.close();
		}
	}

	public Carpeta consultarCarpetaDao(String nombreCarpeta) {
		EntityManager em = getEntityManager();
		try {
			return em.find(Carpeta.class, nombreCarpeta);
		} finally {
			em.close();
		}
	}

	public void crearBloqueDao(Bloque bloque) {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			em.persist(bloque);
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}

	public void crearCarpetaDao(Carpeta carpeta) {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			em.persist(carpeta);
			em.getTransaction().commit();
		} finally {
			em.close();
		}
	}

	public boolean eliminarBloqueDao(Bloque bloque) {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			Bloque b = em.find(Bloque.class, bloque.getNombreBloque());
			if (b != null) {
				em.remove(b);
				em.getTransaction().commit();
				return true;
			}
			return false;
		} finally {
			em.close();
		}
	}

	public boolean eliminarCarpetaDao(Carpeta carpeta) {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			Carpeta c = em.find(Carpeta.class, carpeta.getNombreCarpeta());
			if (c != null) {
				em.remove(c);
				em.getTransaction().commit();
				return true;
			}
			return false;
		} finally {
			em.close();
		}
	}

	public boolean modificarBloqueDao(Bloque bloque) {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			em.merge(bloque);
			em.getTransaction().commit();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		} finally {
			em.close();
		}
	}

	public boolean modificarCarpetaDao(Carpeta carpeta) {
		EntityManager em = getEntityManager();
		try {
			em.getTransaction().begin();
			em.merge(carpeta);
			em.getTransaction().commit();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		} finally {
			em.close();
		}
	}
}