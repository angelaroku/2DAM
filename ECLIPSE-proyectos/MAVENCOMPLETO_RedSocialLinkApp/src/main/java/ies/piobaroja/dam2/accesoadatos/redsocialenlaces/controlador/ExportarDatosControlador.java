package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.dao.DAORedSocialEnlaces;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.ExportarDatosVista;

public class ExportarDatosControlador   implements ActionListener{
	
	private ExportarDatosVista vistaControlador;
	private DAORedSocialEnlaces daoControlador=DAORedSocialEnlaces.getInstancia();

	public ExportarDatosControlador(ExportarDatosVista vistaControlador) {
		this.vistaControlador= vistaControlador;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		System.out.println("Controlador ExportarVista");
		
		String fichero= vistaControlador.getNombFichero();

		if (vistaControlador.isXMLSelected()) {
			System.out.println("Exportando fichero xml");
			if (daoControlador.exportarDatosXML(fichero)) {
				vistaControlador.OK("Exportacion XML correcta");
			}
			else {
				vistaControlador.error("Error al exportar fichero XML");
			}
		}
		if (vistaControlador.isJSONSelected()) {
			System.out.println("Exportando fichero json");
			if (daoControlador.exportarDatosJSON(fichero)) {
				vistaControlador.OK("Exportacion JSON correcta");
			}
			else {
				vistaControlador.error("Error al exportar fichero JSON");
			}
		}
		if (vistaControlador.isCSVSelected()) {
			System.out.println("Exportando fichero CSV");
			if (daoControlador.exportarDatosCSV(fichero)) {
				vistaControlador.OK("Exportacion CSV correcta");
			}
			else {
				vistaControlador.error("Error al exportar fichero CSV");
			}
		}
		if (vistaControlador.isObjSelected()) {
			System.out.println("Exportenado fichero objeto");
			if (daoControlador.exportarDatosOBJ(fichero)) {
				vistaControlador.OK("Exportacion OBJ correcta");
			}
			else {
				vistaControlador.error("Error al exportar fichero OBJ");
			}
		}
	}
	
}
