package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.dao.DAORedSocialEnlaces;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.Bloque;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.CrearBloqueVista;

public class CrearBloqueControlador implements ActionListener{

	private CrearBloqueVista vistaControlador;
	private DAORedSocialEnlaces daoControlador=DAORedSocialEnlaces.getInstancia();
	private Bloque bNew;
	

	public CrearBloqueControlador(CrearBloqueVista vistaControlador) {
		this.vistaControlador= vistaControlador;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		
		System.out.println("Controlador consulta Bloques");

		String nombreNuevoBloque = 	vistaControlador.getNombreVistaBloque();
		ArrayList<String> enlaces = new ArrayList<>(10);
		
		String[] textFieldsEnlacesBloquesVista = new String[] {
			    vistaControlador.getVistaEnlace1(),
			    vistaControlador.getVistaEnlace2(),
			    vistaControlador.getVistaEnlace3(),
			    vistaControlador.getVistaEnlace4(),
			    vistaControlador.getVistaEnlace5(),
			    vistaControlador.getVistaEnlace6(),
			    vistaControlador.getVistaEnlace7(),
			    vistaControlador.getVistaEnlace8(),
			    vistaControlador.getVistaEnlace9(),
			    vistaControlador.getVistaEnlace10()
			};
		
		//Comprobacion si cada textfield de ENLACE NO ESTA VACIO = agregar al bloque
		//Uso de array texFields para no repetir codigo "if" para cada enlace
		
		for (int i = 0; i < textFieldsEnlacesBloquesVista.length; i++) {
		    if (!textFieldsEnlacesBloquesVista[i].equals("")) {
		        enlaces.add(textFieldsEnlacesBloquesVista[i]);
		    }
		}
		
	    // VALIDACIONES:  | Nombre | MIN 1 enlace | MAX 10 enlaces
		
	    if (nombreNuevoBloque.equals("")) {
	        vistaControlador.ERROR("El nombre del bloque no puede estar vacío.");
	        return;
	    }

	    if (enlaces.size() == 0) {
	        vistaControlador.ERROR("Debes introducir al menos 1 enlace.");
	        return;
	    }
	    
	    if (enlaces.size() > 10) {
	        vistaControlador.ERROR("No puedes introducir más de 10 enlaces.");
	        return;
	    }

	    // NUEVO BLOQUE con los datos agregados
	    bNew = new Bloque(nombreNuevoBloque, enlaces);

	    //Se muestra por consola antes de crear
	    System.out.println("Creando bloque: " + nombreNuevoBloque);
	    for (int i = 0; i < enlaces.size(); i++) {
	        System.out.println("Enlace " + (i+1) + ": " + enlaces.get(i));
	    }

	    // CONECTAMOS --> NUEVO BLOQUE al DAO
	    daoControlador.crearBloqueDao(bNew);
	    vistaControlador.OK();
		
	}

}
