package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo;

import java.util.ArrayList;
import java.util.Iterator;


public class BibliotecaPropia {

	private ArrayList<Bloque> bloques;
	private ArrayList<Carpeta> carpetas;
	private ArrayList<Mapa> mapas;
	
	//constructor de  biblioteca con  cada elemento:
	public BibliotecaPropia() {
		bloques = new ArrayList<>();	
		carpetas = new ArrayList<>();	
		mapas = new ArrayList<>();	
	}
	
	// metodos CREAR , ELIMINAR, MODIFICAR , CONSULTAR
	//para cada elemento
	
	public void  crearBloque(Bloque b) {
		bloques.add(b);
	}
	public void  crearCarpeta(Carpeta c) {
		carpetas.add(c);
	}
	public void  crearMapa(Mapa m) {
		mapas.add(m);
	}
	
	public boolean eliminarBloque(String nombreBloque) {
		Iterator<Bloque> it=bloques.iterator();
		while(it.hasNext()) {
			if (it.next().getNombreBloque()==nombreBloque) {
				it.remove();
				return true;
			}
		}		
		return false;	
	}
	
	public boolean eliminarCarpeta(String nombreCarpeta) {
		Iterator<Carpeta> it=carpetas.iterator();
		while(it.hasNext()) {
			if (it.next().getNombreCarpeta() ==nombreCarpeta) {
				it.remove();
				return true;
			}
		}		
		return false;	
	}
	
	public boolean eliminarMapa(String nombreMapa) {
		Iterator<Mapa> it=mapas.iterator();
		while(it.hasNext()) {
			if (it.next().getNombreMapa() ==nombreMapa) {
				it.remove();
				return true;
			}
		}		
		return false;	
	}
	
	public boolean modificarBloque (Bloque b) {
		for (Bloque bModif: bloques) {
			if (bModif.getNombreBloque()==b.getNombreBloque()) {
				bModif.setEnlaces(b.getEnlaces());
				bModif.setNombreBloque(b.getNombreBloque());
				return true;
			}
		}
		return false;
	}
	
	public boolean modificarCarpeta (Carpeta c) {
		for (Carpeta cModif: carpetas) {
			if (cModif.getNombreCarpeta()==c.getNombreCarpeta()) {
				cModif.setColorCarpeta(c.getColorCarpeta());
				cModif.setNombreCarpeta(c.getNombreCarpeta());
				return true;
			}
		}
		return false;
	}
	
	public boolean modificarMapa (Mapa m) {
		for (Mapa mModif: mapas) {
			if (mModif.getNombreMapa()==m.getNombreMapa()) {
				mModif.setUnionesMapa(m.isUnionesMapa());
				mModif.setSeccionesMapa(m.isSeccionesMapa());
				mModif.setCuadroTexto(m.getCuadroTexto());
				mModif.setBloquesMapas(m.getBloquesMapas());
				mModif.setNombreMapa(m.getNombreMapa());
				return true;
			}
		}
		return false;
	}
	
	
	
	public Bloque consultarBloque(String nombreBloque) {
		for (Bloque b: bloques) {
			if (b.getNombreBloque()==nombreBloque) {
				return b;
			}
		}		
		return null;
	}
	
	public Carpeta consultarCarpeta(String nombreCarpeta) {
		for (Carpeta c: carpetas) {
			if (c.getNombreCarpeta()==nombreCarpeta) {
				return c;
			}
		}		
		return null;
	}
	
	public Mapa consultarMapa(String nombreMapa) {
		for (Mapa m: mapas) {
			if (m.getNombreMapa()==nombreMapa) {
				return m;
			}
		}		
		return null;
	}

	
}
