package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.dao.DAORedSocialEnlaces;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.Bloque;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.CrearBloqueVista;

public class CrearBloqueControlador implements ActionListener{

	private CrearBloqueVista vistaControlador;
	private DAORedSocialEnlaces daoControlador=DAORedSocialEnlaces.getInstancia();
	private Bloque bNew;
	

	public CrearBloqueControlador(CrearBloqueVista vistaControlador) {
		this.vistaControlador= vistaControlador;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		
		String nombreNuevoBloque = 	vistaControlador.getNombreVistaBloque();
		ArrayList<String> enlaces = new ArrayList<>(10);
		bNew = null;
				
		enlaces.add(vistaControlador.getVistaEnlace1());
		enlaces.add(vistaControlador.getVistaEnlace2());
		enlaces.add(vistaControlador.getVistaEnlace3());
		enlaces.add(vistaControlador.getVistaEnlace4());
		enlaces.add(vistaControlador.getVistaEnlace5());
		enlaces.add(vistaControlador.getVistaEnlace6());
		enlaces.add(vistaControlador.getVistaEnlace7());
		enlaces.add(vistaControlador.getVistaEnlace8());
		enlaces.add(vistaControlador.getVistaEnlace9());
		enlaces.add(vistaControlador.getVistaEnlace10());
		
		System.out.println("Primer enlace: " + enlaces.get(0));
		System.out.println("Segundo enlace: " + enlaces.get(1));
		System.out.println("Tercer enlace: " + enlaces.get(2));
		System.out.println("Cuarto enlace: " + enlaces.get(3));
		System.out.println("Quinto enlace: " + enlaces.get(4));
		System.out.println("Sexto enlace: " + enlaces.get(5));
		System.out.println("Septimo enlace: " + enlaces.get(6));
		System.out.println("Octavo enlace: " + enlaces.get(7));
		System.out.println("Noveno enlace: " + enlaces.get(8));
		System.out.println("Decimo enlace: " + enlaces.get(9));

		System.out.println("Controlador consulta Bloques");

		bNew.setNombreBloque(nombreNuevoBloque);
		bNew.setEnlaces(enlaces);
		daoControlador.crearBloqueDao(bNew);
		vistaControlador.OK();
		
		
	}

}
