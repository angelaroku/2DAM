package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.dao.DAORedSocialEnlaces;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.Carpeta;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.CrearCarpetaVista;

public class CrearCarpetaControlador implements ActionListener{

	private CrearCarpetaVista vistaControlador;
	private DAORedSocialEnlaces daoControlador=DAORedSocialEnlaces.getInstancia();
	private Carpeta cNew;
	

	public CrearCarpetaControlador(CrearCarpetaVista vistaControlador) {
		this.vistaControlador= vistaControlador;
	}


	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		String nombreNuevaCarpeta = vistaControlador.getNombreVistaCarpeta();
		cNew = null;
		cNew.setNombreCarpeta(nombreNuevaCarpeta);
		daoControlador.crearCarpetaDao(cNew);
		vistaControlador.OK();
	}

}
