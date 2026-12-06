package ies.piobaroja.dam2.accesoadatos.redsocialenlaces;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
/*
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.AltaMensajeroVista;
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.BajaMensajeroVista;
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.ConsultaMensajeroVista;
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.ModificacionMensajeroVista;
*/
import javax.swing.JMenu;

public class MenuGenColecciones extends JFrame implements ActionListener{
	
	private JMenuItem  mntmCrear;
	private JMenuItem mntmEliminar;
	private JMenuItem mntmModificar;
	private JMenuItem mntmConsultar;
	
	
	public MenuGenColecciones() {
		
		setTitle("Biblioteca Propia");
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu mnBloques = new JMenu("Bloques");
		menuBar.add(mnBloques);
		
		JMenu mnCarpetas = new JMenu("Carpetas");
		menuBar.add(mnCarpetas);
		
		JMenu mnMapas = new JMenu("Mapas");
		menuBar.add(mnMapas);
		
		mntmCrear = new JMenuItem("Crear");
		mnMapas.add(mntmCrear);
		
		mntmEliminar = new JMenuItem("Eliminar");
		mnMapas.add(mntmEliminar);
		
		mntmModificar = new JMenuItem("Modificar");
		mnMapas.add(mntmModificar);
		
		mntmConsultar = new JMenuItem("Consultar");
		mnMapas.add(mntmConsultar);
		
	}


	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		/*
		if (e.getSource()==mntmAlta) {
			System.out.println("Alta mensajero");
			this.setContentPane(new AltaMensajeroVista());
			setVisible(true);
		}
		else if (e.getSource()==mntmBaja) {
			System.out.println("Baja mensajero");
			this.setContentPane(new BajaMensajeroVista());
			setVisible(true);
		}
		else if (e.getSource()==mntmConsulta) {
			System.out.println("Consulta mensajero");
			this.setContentPane(new ConsultaMensajeroVista());
			setVisible(true);			
		}
		else if (e.getSource()==mntmModificacion) {
			System.out.println("Modificación mensajero");
			this.setContentPane(new ModificacionMensajeroVista());
			setVisible(true);			
			
		}*/
	}
	
	

}
