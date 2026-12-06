package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.dao.DAORedSocialEnlaces;

public class BibliotecaPropia {
	private DAORedSocialEnlaces dao;

	public BibliotecaPropia() {
		dao = DAORedSocialEnlaces.getInstancia();
	}

	// metodos CREAR , ELIMINAR, MODIFICAR , CONSULTAR los reales
	// para cada elemento

	public void crearBloque(Bloque b) {
		dao.crearBloqueDao(b);
	}

	public boolean eliminarBloque(String nombreBloque) {
		Bloque b = dao.consultarBloqueDao(nombreBloque);
		if (b != null) {
			return dao.eliminarBloqueDao(b);
		}
		return false;
	}

	public boolean modificarBloque(Bloque b) {
		return dao.modificarBloqueDao(b);
	}

	public Bloque consultarBloque(String nombreBloque) {
		return dao.consultarBloqueDao(nombreBloque);
	}

	public void crearCarpeta(Carpeta c) {
		dao.crearCarpetaDao(c);
	}

	public boolean eliminarCarpeta(String nombreCarpeta) {
		Carpeta c = dao.consultarCarpetaDao(nombreCarpeta);
		if (c != null) {
			return dao.eliminarCarpetaDao(c);
		}
		return false;
	}

	public boolean modificarCarpeta(Carpeta c) {
		return dao.modificarCarpetaDao(c);
	}

	public Carpeta consultarCarpeta(String nombreCarpeta) {
		return dao.consultarCarpetaDao(nombreCarpeta);
	}

}
