package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.dao.DAORedSocialEnlaces;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.Mapa;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.CrearMapaVista;

public class CrearMapaControlador implements ActionListener{

	private CrearMapaVista vistaControlador;
	private DAORedSocialEnlaces daoControlador=DAORedSocialEnlaces.getInstancia();
	private Mapa mNew;
	

	public CrearMapaControlador(CrearMapaVista vistaControlador) {
		this.vistaControlador= vistaControlador;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub

		String nombreNuevoMapa = vistaControlador.getNombreVistaMapa();
		mNew = null;
		mNew.setNombreMapa(nombreNuevoMapa);
		daoControlador.crearMapaDao(mNew);
		vistaControlador.OK();
	}

}
