package ies.piobaroja.dam2.accesoadatos.mensajeria.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import ies.piobaroja.dam2.accesoadatos.mensajeria.dao.DAOMensajeria;
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.ConsultaEnviosPorTipoVista;


public class ConsultaEnviosPorTipoControlador implements ActionListener{

	private DAOMensajeria dao=DAOMensajeria.getInstancia();
	private ConsultaEnviosPorTipoVista vista;
	
	public ConsultaEnviosPorTipoControlador(
			ConsultaEnviosPorTipoVista vista) {
		this.vista=vista;
	}
	
	
	public String[][] consultarPaquetes(int tipo) {
		
		String[][] paquetes=null;
		return paquetes;
			
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		int tipo=vista.getTipo();
		String[][] cartas=dao.consultarCartas(tipo);
		if (cartas!=null) {
			vista.setTablaCartas(cartas);
		}
		String[][] paquetes=dao.consultarPaquetes(tipo);
		if (paquetes!=null) {
			vista.setTablaPaquete(paquetes);
		}
	}

}
