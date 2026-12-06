package ies.piobaroja.dam2.accesoadatos.mensajeria.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import ies.piobaroja.dam2.accesoadatos.mensajeria.dao.DAOMensajeria;
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.AltaEnvioVista;

public class AltaEnvioControlador implements ActionListener{

	private DAOMensajeria dao=DAOMensajeria.getInstancia();
	private AltaEnvioVista vista;

	public AltaEnvioControlador(AltaEnvioVista vista) {
		this.vista=vista;
	}


	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
		System.out.println("Alta Envio");
		String fecha=vista.getFecha();
		String origen=vista.getDirOrigen();
		String destino=vista.getDirDestino();
		try {
			if (vista.isCarta()) {
				double precio=Double.parseDouble(vista.getPrecio());
				dao.altaCarta(fecha, origen, destino, precio);
								
			}
			else {
				double peso=Double.parseDouble(vista.getPeso());
				double precioKilo=Double.parseDouble(vista.getPrecioKilo());
				dao.altaPaquete(fecha, origen, destino, peso, precioKilo);				
			}
			vista.OK();
		} catch (NumberFormatException ne) {
			System.out.println("Formato incorrecto");
			vista.error("Datos incorrectos");

		}
	}

}
