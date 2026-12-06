package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.dao.DAORedSocialEnlaces;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.Bloque;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.ConsultarBloqueVista;

public class ConsultarBloqueControlador implements ActionListener {

	private ConsultarBloqueVista vistaControlador;
	private DAORedSocialEnlaces daoControlador=DAORedSocialEnlaces.getInstancia();
	

	public ConsultarBloqueControlador(ConsultarBloqueVista vistaControlador) {
		this.vistaControlador= vistaControlador;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		System.out.println("Controlador consulta Bloques");
		
		String nombreBloque = vistaControlador.getToolTipText();
		Bloque bControlador = daoControlador.consultarBloqueDao(nombreBloque);
		
		if (bControlador == null) {
			vistaControlador.ERROR("No existe un bloque con ese nombre");
		} else {
			vistaControlador.setName(bControlador.getNombreBloque());
		}
		
	}

}
