package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.dao;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.BibliotecaPropia;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.Bloque;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.Carpeta;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.Mapa;

public class DAORedSocialEnlaces {
	
	private static DAORedSocialEnlaces instancia=null;
	
	private BibliotecaPropia bibliotecaPropia;
	
	private  DAORedSocialEnlaces() {
		bibliotecaPropia = new BibliotecaPropia();
	}
	
	
	public static  DAORedSocialEnlaces getInstancia() {
		if (instancia == null) {
			instancia=new  DAORedSocialEnlaces();
		}
		return instancia;
	}
	
	
	public Mapa consultarMapaDao(String nombreMapa) {
		Mapa mDao =  bibliotecaPropia.consultarMapa(nombreMapa);
		return mDao;
	}
	public Bloque consultarBloqueDao(String nombreBloque) {
		Bloque bDao =  bibliotecaPropia.consultarBloque(nombreBloque);
		return bDao;
	}
	public Carpeta consultarCarpetaDao(String nombreCarpeta) {
		Carpeta cDao =  bibliotecaPropia.consultarCarpeta(nombreCarpeta);
		return cDao;
	}
	
	
	public void crearMapaDao(Mapa mDao ) {
		bibliotecaPropia.crearMapa(mDao );
	}
	public void crearBloqueDao(Bloque bDao) {
		bibliotecaPropia.crearBloque(bDao);
	}
	public void  crearCarpetaDao(Carpeta cDao ) {
		bibliotecaPropia.crearCarpeta(cDao);
	}
	
	
	public void eliminarMapaDao(Mapa mDao ) {
		bibliotecaPropia.eliminarMapa(mDao.getNombreMapa());		
	}
	public void eliminarBloqueDao(Bloque bDao) {
		bibliotecaPropia.eliminarBloque(bDao.getNombreBloque());		
	}
	public void  eliminarCarpetaDao(Carpeta cDao ) {
		bibliotecaPropia.eliminarCarpeta(cDao.getNombreCarpeta());		
	}
	
	
	public void modificarMapaDao(Mapa mDao ) {
		bibliotecaPropia.modificarMapa(mDao );
	}
	public void modificarBloqueDao(Bloque bDao) {
		bibliotecaPropia.modificarBloque(bDao);
	}
	public void  modificarCarpetaDao(Carpeta cDao ) {
		bibliotecaPropia.modificarCarpeta(cDao);
	}
	
	
	
}