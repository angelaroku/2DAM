package ies.piobaroja.dam2.accesoadatos.mensajeria.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import ies.piobaroja.dam2.accesoadatos.mensajeria.dao.DAOMensajeria;
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.ModificacionMensajeroVista;

public class ModificacionMensajeroConstrolador implements ActionListener{

	private ModificacionMensajeroVista vista;
	private DAOMensajeria dao=DAOMensajeria.getInstancia();
	
	public ModificacionMensajeroConstrolador(ModificacionMensajeroVista vista) {
		this.vista=vista;		
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		try {
			int codigo=Integer.parseInt(vista.getCodigo());
			double sueldo=Double.parseDouble(vista.getSueldo());
			dao.modificarMensajero(codigo, vista.getNombre() ,sueldo);
			vista.OK();
		}
		catch (NumberFormatException nfe) {
			vista.error("Codigo y sueldo deben ser numericos");
		}
		
	}

}
