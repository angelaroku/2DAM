package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.dao.DAORedSocialEnlaces;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.Carpeta;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.ConsultarCarpetaVista;

public class ConsultarCarpetaControlador implements ActionListener{

	private ConsultarCarpetaVista vistaControlador;
	private DAORedSocialEnlaces daoControlador=DAORedSocialEnlaces.getInstancia();
	
	public ConsultarCarpetaControlador(ConsultarCarpetaVista vistaControlador) {
		this.vistaControlador= vistaControlador;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		System.out.println("Controlador consulta Carpetas");
		
		String nombreCarpeta = vistaControlador.getToolTipText();
		Carpeta cControlador = daoControlador.consultarCarpetaDao(nombreCarpeta);
		
		if (cControlador == null) {
			vistaControlador.ERROR("No existe un bloque con ese nombre");
		} else {
			vistaControlador.setName(cControlador.getNombreCarpeta());
		}
		
	}

}
