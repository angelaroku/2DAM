package ies.piobaroja.dam2.accesoadatos.mensajeria.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import ies.piobaroja.dam2.accesoadatos.mensajeria.dao.DAOMensajeria;
import ies.piobaroja.dam2.accesoadatos.mensajeria.modelo.Mensajero;
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.ConsultaMensajeroVista;

public class ConsultaMensajeroControlador implements ActionListener{

	private ConsultaMensajeroVista vista;
	private DAOMensajeria dao=DAOMensajeria.getInstancia();
	
	public ConsultaMensajeroControlador(ConsultaMensajeroVista vista) {
		this.vista=vista;
	}
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		System.out.println("Controlador consulta");
		try {
			int codigo=Integer.parseInt(vista.getCodigo());
			Mensajero m=dao.consultaMensajero(codigo);
			if (m==null) {
				vista.error("Mensajero con eso codigo no exite");
			}
			else {
				vista.setNombre(m.getNombre());
				vista.setSueldo(m.getSueldo());
				vista.setNumMaxEnvios(m.getNumMaxEnvios());
			}
		}
		catch (NumberFormatException nfe) {
			vista.error("El codigo debe ser entero");
		}
	}

}
