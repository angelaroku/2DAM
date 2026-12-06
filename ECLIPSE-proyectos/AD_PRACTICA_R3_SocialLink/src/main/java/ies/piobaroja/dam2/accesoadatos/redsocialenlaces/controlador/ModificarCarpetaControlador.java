package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.ModificarCarpetaVista;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.dao.DAORedSocialEnlaces;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.Carpeta;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.TipoColor;

public class ModificarCarpetaControlador implements ActionListener{
	private ModificarCarpetaVista vistaControlador;
	private DAORedSocialEnlaces daoControlador=DAORedSocialEnlaces.getInstancia();
	
	

	public ModificarCarpetaControlador(ModificarCarpetaVista vistaControlador) {
		this.vistaControlador= vistaControlador;
	}


	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		String nombreOriginal_Carpeta = vistaControlador.getNombreOriginalCarpeta();
		
		String nombreNuevo_Carpeta = vistaControlador.getNombreModificadoCarpeta();
		TipoColor colorNuevo_Carpeta= vistaControlador.getColorModificadoSeleccionado();
		
		//VALIDACIONES
		if (nombreOriginal_Carpeta.equals("")) {
			vistaControlador.ERROR("Debes escribir un nombre de carpeta para cargar los datos");
		}
		if (nombreNuevo_Carpeta.equals("")) {
			vistaControlador.ERROR("El nuevo nombre no puede estar vacío");
		}
	
		
		Carpeta cOriginal = daoControlador.consultarCarpetaDao(nombreOriginal_Carpeta);
		if (cOriginal == null) {
			vistaControlador.ERROR("Esta carpeta no existe, pruebe de nuevo");
		}else {
			cOriginal.setNombreCarpeta(nombreNuevo_Carpeta);
			cOriginal.setColorCarpeta(colorNuevo_Carpeta);

			boolean modificado = daoControlador.modificarCarpetaDao(cOriginal);

		    if (modificado)
		        vistaControlador.OK();
		    else
		        vistaControlador.ERROR("Error modificando la carpeta");
			
		}
	}

}
