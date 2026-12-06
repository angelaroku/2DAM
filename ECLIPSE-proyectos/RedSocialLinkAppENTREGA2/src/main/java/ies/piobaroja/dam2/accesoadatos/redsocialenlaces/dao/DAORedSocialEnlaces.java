package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.dao;


import java.io.File;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.BibliotecaPropia;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.Bloque;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.Carpeta;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.Mapa;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;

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
	
	
	public boolean exportarDatosXML(String NombreElementoExportar) {
		String ruta = "ficheros/xml" + NombreElementoExportar +".xml";
		File file = new File(ruta);
		try {
			if (NombreElementoExportar == "Bloques") {
				
				JAXBContext contexto = 	JAXBContext.newInstance(Bloque.class);
				Marshaller marshaller = contexto.createMarshaller();
				marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
				marshaller.marshal(contexto, file);
				
			} else if (NombreElementoExportar == "Mapas") {
				JAXBContext contexto = 	JAXBContext.newInstance(Mapa.class);
				Marshaller marshaller = contexto.createMarshaller();
				marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
				marshaller.marshal(contexto, file);
				
			} else if(NombreElementoExportar == "Carpetas") {
				JAXBContext contexto = 	JAXBContext.newInstance(Carpeta.class);
				Marshaller marshaller = contexto.createMarshaller();
				marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
				marshaller.marshal(contexto, file);
				
			} else {
				System.out.println("El elemento introducido no es correcto");
			}

		} catch (JAXBException e) {
			// TODO Auto-generated catch block
				e.printStackTrace();
				return false;
		}
		return true;

	}
	
	public boolean exportarDatosJSON(String NombreElementoExportar) {
		return true;

	}

	public boolean exportarDatosCSV(String NombreElementoExportar) {
		return true;

	}
	public boolean exportarDatosOBJ(String NombreElementoExportar) {
		return true;

	}
	
	
}