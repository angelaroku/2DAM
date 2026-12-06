package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador;


import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.dao.DAORedSocialEnlaces;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.Mapa;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.ConsultarMapaVista;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ConsultarMapaControlador implements ActionListener {
	
	private ConsultarMapaVista vistaControlador;
	private DAORedSocialEnlaces daoControlador=DAORedSocialEnlaces.getInstancia();
	
	public ConsultarMapaControlador(ConsultarMapaVista vistaControlador) {
		this.vistaControlador= vistaControlador;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub 
		System.out.println("Controlador consulta Mapas");
		
		String nombreMapa = vistaControlador.getToolTipText();
		Mapa mControlador = daoControlador.consultarMapaDao(nombreMapa);
			
			
			
		if (mControlador == null) {
			vistaControlador.ERROR("No hay ningun mapa registrado con ese nombre");
		} else {
			vistaControlador.setName(mControlador.getNombreMapa());
		}
	}

	

}


/*
 * 
 * package ies.piobaroja.dam2.accesoadatos.mensajeria.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.ConsultaMensajeroVista;

public class ConsultaMensajeroControlador implements ActionListener{

	private ConsultaMensajeroVista vista;
	
	public ConsultaMensajeroControlador(ConsultaMensajeroVista vista) {
		this.vista = vista;
	}
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub

		System.out.println("Controlador consulta Mensajerto");
		
		
	}

}
 * 
 * 
 * */
