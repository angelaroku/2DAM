package ies.piobaroja.dam2.accesoadatos.mensajeria.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import ies.piobaroja.dam2.accesoadatos.mensajeria.dao.DAOMensajeria;
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.AsignarEnvioVista;

public class AsignarEnvioControlador implements ActionListener{

	private AsignarEnvioVista vista;
	private DAOMensajeria dao=DAOMensajeria.getInstancia();
	
	public AsignarEnvioControlador(AsignarEnvioVista vista) {
		this.vista=vista;
	}


	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		try {
			int codigoE=Integer.parseInt(vista.getCodigoEnvio());
			int codigoM=Integer.parseInt(vista.getCodigoMensajero());
			dao.asignarEnvio(codigoE, codigoM);
			vista.OK();
		} catch (NumberFormatException ne) {
			System.out.println("Formato incorrecto");
			vista.error("Formato incorrecto");
		}
	} 

}