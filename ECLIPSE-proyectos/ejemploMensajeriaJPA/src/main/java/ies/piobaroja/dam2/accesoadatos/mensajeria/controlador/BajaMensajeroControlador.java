package ies.piobaroja.dam2.accesoadatos.mensajeria.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import ies.piobaroja.dam2.accesoadatos.mensajeria.dao.DAOMensajeria;
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.BajaMensajeroVista;

public class BajaMensajeroControlador implements ActionListener{

	private BajaMensajeroVista vista;
	private DAOMensajeria dao=DAOMensajeria.getInstancia();
	
	public BajaMensajeroControlador(BajaMensajeroVista vista) {
		this.vista=vista;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		try {
			int codigo=Integer.parseInt(vista.getCodigo());
			boolean resultado=dao.bajaMensajero(codigo);
			if (resultado==false) {
				vista.error("Codigo no encontrado");
			}
			else {
				vista.OK();
				vista.resetCodigo();
			}
		}
		catch (NumberFormatException nfe) {
			vista.error("El codigo debe ser numérico");
		}
	}

}
