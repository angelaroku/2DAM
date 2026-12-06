package ies.piobaroja.dam2.accesoadatos.mensajeria.modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlRootElement(name="mensajeria")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(propOrder= {"mensajeros"})
public class Mensajeria implements Serializable{

	@XmlElement(name="mensajero")
	@XmlElementWrapper(name="mensajeros")
	private ArrayList<Mensajero> mensajeros;
	

	public Mensajeria() {
		mensajeros=new ArrayList<>();
	}
	
	public void altaMensajero(Mensajero m) {
		mensajeros.add(m);
	}
	
	public boolean bajaMensajero(int codigo) {
		Iterator<Mensajero> it=mensajeros.iterator();
		while(it.hasNext()) {
			if (it.next().getCodigo()==codigo) {
				it.remove();
				return true;
			}
		}		
		return false;
	}
	
	public Mensajero consultaMensajero(int codigo) {
		for (Mensajero m: mensajeros) {
			if (m.getCodigo()==codigo) {
				return m;
			}
		}		
		return null;
	}
	
	public boolean modificarMensajero (Mensajero m) {
		for (Mensajero mModif: mensajeros) {
			if (mModif.getCodigo()==m.getCodigo()) {
				mModif.setSueldo(m.getSueldo());
				mModif.setNombre(m.getNombre());
				return true;
			}
		}
		
		return false;
	}
	
	public  ArrayList<Mensajero> getMensajeros() {
		return mensajeros;
	}
}
