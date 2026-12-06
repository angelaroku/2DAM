package ies.piobaroja.dam2.accesoadatos.mensajeria.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import ies.piobaroja.dam2.accesoadatos.mensajeria.dao.DAOMensajeria;
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.AltaMensajeroVista;

public class AltaMensajeroControlador implements ActionListener{

	private AltaMensajeroVista vista;
	private DAOMensajeria dao=DAOMensajeria.getInstancia();
	
	public AltaMensajeroControlador(AltaMensajeroVista vista) {
		this.vista=vista;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		String nombre=vista.getNombre();
		try {
			double sueldo=Double.parseDouble(vista.getSueldo());
			System.out.println("Controlador alta mensajero");
			System.out.println("Nombre:"+nombre);
			System.out.println("Sueldo:"+sueldo);
			//TODO Llamar al modelo
			dao.altaMensajero(nombre, sueldo);			
			vista.OK();
			
		} catch (NumberFormatException nfe) {
			System.out.println("Error sueldo: debe ser numerico");
			vista.error("El sueldo deber ser numerico");
		}
		
		
		
		
	}

}
