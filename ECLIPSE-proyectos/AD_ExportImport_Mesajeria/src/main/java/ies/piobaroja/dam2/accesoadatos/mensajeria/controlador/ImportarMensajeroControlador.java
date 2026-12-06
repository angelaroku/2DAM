package ies.piobaroja.dam2.accesoadatos.mensajeria.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import ies.piobaroja.dam2.accesoadatos.mensajeria.dao.DAOMensajeria;
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.ExportarMensajeroVista;
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.ImportarMensajeroVista;

public class ImportarMensajeroControlador implements ActionListener{

	private ImportarMensajeroVista vista;
	private DAOMensajeria dao=DAOMensajeria.getInstancia();
	
	public ImportarMensajeroControlador(ImportarMensajeroVista vista) {
		this.vista=vista;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		String fichero=vista.getNombFichero();
		if (vista.isXMLSelected()) {
			System.out.println("Importando fichero xml");
			if (dao.importMensajerosXML(fichero)) {
				vista.OK("Importacion XML correcta");
			}
			else {
				vista.error("Error al importar fichero XML");
			}
		}
		if (vista.isJSONSelected()) {
			System.out.println("Importado fichero json");
			if (dao.importMensajerosJSON(fichero)) {
				vista.OK("Importacion JSON correcta");
			}
			else {
				vista.error("Error al importar fichero JSON");
			}
		}
		if (vista.isCSVSelected()) {
			System.out.println("Exportando fichero CSV");
			if (dao.exportarMensajerosCSV(fichero)) {
				vista.OK("Exportacion CSV correcta");
			}
			else {
				vista.error("Error al exportar fichero CSV");
			}
		}
		if (vista.isObjSelected()) {
			System.out.println("Importacion fichero objeto");
			if (dao.importMensajerosOBJ(fichero)) {
				vista.OK("Importacion OBJ correcta");
			}
			else {
				vista.error("Error al exportar fichero OBJ");
			}
		}
	}

}
