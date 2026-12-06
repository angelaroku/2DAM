package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador;


import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.ConsultarMapaVista;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ConsultarMapaControlador implements ActionListener {
	
	private ConsultarMapaVista vista;
	
	
	public ConsultarMapaControlador(ConsultarMapaVista vista) {
		super();
		this.vista = vista;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub

		System.out.println("Controlador consulta Mapas");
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
