package ies.piobaroja.dam2.accesoadatos.mensajeria.modelo;

import java.util.ArrayList;
import java.util.Iterator;

public class Mensajeria {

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
	
}
