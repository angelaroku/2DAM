package ies.piobaroja.dam2.accesoadatos.mensajeria;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;

import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.AltaMensajeroVista;
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.BajaMensajeroVista;
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.ConsultaMensajeroVista;
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.ExportarMensajeroVista;
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.ImportarMensajeroVista;
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.ModificacionMensajeroVista;

public class Menu extends JFrame implements ActionListener{
	
	private JMenuItem mntmAlta;
	private JMenuItem mntmBaja;
	private JMenuItem mntmConsulta;
	private JMenuItem mntmModificacion;
	private JMenuItem mntmExport;
	private JMenuItem mntmImport;
	
	public Menu() {
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu mnMensajero = new JMenu("Mensajero");
		menuBar.add(mnMensajero);
		
		mntmAlta = new JMenuItem("Alta");
		mnMensajero.add(mntmAlta);
		mntmAlta.addActionListener(this);
		
		mntmBaja = new JMenuItem("Baja");
		mnMensajero.add(mntmBaja);
		mntmBaja.addActionListener(this);
		
		mntmConsulta = new JMenuItem("Consulta");
		mnMensajero.add(mntmConsulta);
		mntmConsulta.addActionListener(this);
		
		mntmModificacion = new JMenuItem("Modificacion");
		mnMensajero.add(mntmModificacion);
		mntmModificacion.addActionListener(this);
		
		JMenu mnFicheros = new JMenu("Ficheros");
		menuBar.add(mnFicheros);
		
		mntmImport = new JMenuItem("Import");
		mnFicheros.add(mntmImport);
		mntmImport.addActionListener(this);
		
		mntmExport = new JMenuItem("Export");
		mnFicheros.add(mntmExport);
		mntmExport.addActionListener(this);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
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
			
		}
		else if (e.getSource()==mntmExport) {
			System.out.println("Exportacion de ficheros");
			this.setContentPane(new ExportarMensajeroVista());
			setVisible(true);	
		}
		else if (e.getSource()==mntmImport) {
			System.out.println("Importar de ficheros");
			this.setContentPane(new ImportarMensajeroVista());
			setVisible(true);
		}
		
	}
	
	 

}
