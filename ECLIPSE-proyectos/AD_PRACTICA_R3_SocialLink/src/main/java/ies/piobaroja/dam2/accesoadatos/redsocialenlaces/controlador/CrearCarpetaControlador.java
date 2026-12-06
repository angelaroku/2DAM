package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.dao.DAORedSocialEnlaces;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.Carpeta;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.TipoColor;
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
		TipoColor colorNuevaCarpeta = vistaControlador.getColorSeleccionado();
		
		
		//VALIDACIONES 
		   if (nombreNuevaCarpeta.equals("")) {
		        vistaControlador.ERROR("El nombre del bloque no puede estar vacío.");
		        return;
		    }
		   
		   //Validacion que revisa si se selecciona color o no
		   
		    if (colorNuevaCarpeta == null) {
		    	// Sino se selecciona color, elegir constructor sin color y cresr una nueva carpeta sin color
		        cNew = new Carpeta(nombreNuevaCarpeta);
		    } else {
		    	// Si se selecciona color, elegir constuctor con color y crear una nueva carpeta
		        cNew = new Carpeta(nombreNuevaCarpeta, colorNuevaCarpeta);
		    }

		    //GUARDO NUEVA CARPETA EN EL DAO +  control de errores
		    try {
		        daoControlador.crearCarpetaDao(cNew);
		        vistaControlador.OK();
		    } catch (Exception ex) {
		        vistaControlador.ERROR("Error al crear la carpeta: " + ex.getMessage());
		    }
	}
}
