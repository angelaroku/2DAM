package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.dao.DAORedSocialEnlaces;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.Bloque;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.ModificarBloqueVista;

public class ModificarBloqueControlador implements ActionListener {
	private ModificarBloqueVista vistaControlador;
	private DAORedSocialEnlaces daoControlador=DAORedSocialEnlaces.getInstancia();
	

	public ModificarBloqueControlador(ModificarBloqueVista vistaControlador) {
		this.vistaControlador = vistaControlador;
	}


	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub

        String nombreOriginal_BLOQUE = vistaControlador.getNombreOriginalBloque();
        String nombreNuevo_BLOQUE = vistaControlador.getNombreModificadoBloque();
        ArrayList<String> enlacesNuevos = vistaControlador.getEnlacesModificados();

        if(nombreOriginal_BLOQUE.equals("")) {
            vistaControlador.ERROR("Debes escribir un nombre de bloque para cargar los datos");
            return;
        }
        if(nombreNuevo_BLOQUE.equals("")) {
            vistaControlador.ERROR("El nuevo nombre no puede estar vacío");
            return;
        }

        Bloque bloqueOriginal = daoControlador.consultarBloqueDao(nombreOriginal_BLOQUE);

        if(bloqueOriginal == null) {
            vistaControlador.ERROR("Este bloque no existe, pruebe de nuevo");
            return;
        }

        bloqueOriginal.setNombreBloque(nombreNuevo_BLOQUE);
        bloqueOriginal.setEnlaces(enlacesNuevos);

        boolean modificado = daoControlador.modificarBloqueDao(bloqueOriginal);

        if(modificado) vistaControlador.OK();
        else vistaControlador.ERROR("Error modificando el bloque");
    }

}
