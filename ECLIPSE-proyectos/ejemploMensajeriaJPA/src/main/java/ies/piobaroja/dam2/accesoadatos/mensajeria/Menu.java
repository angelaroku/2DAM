package ies.piobaroja.dam2.accesoadatos.mensajeria;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;

import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.AltaEnvioVista;
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.AltaMensajeroVista;
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.AsignarEnvioVista;
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.BajaMensajeroVista;
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.ConsultaEnviosPorTipoVista;
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.ConsultaMensajeroVista;
import ies.piobaroja.dam2.accesoadatos.mensajeria.vista.ModificacionMensajeroVista;

public class Menu extends JFrame implements ActionListener{
	
	private JMenuItem mntmAlta;
	private JMenuItem mntmBaja;
	private JMenuItem mntmConsulta;
	private JMenuItem mntmModificacion;
	
	// Envios
	private JMenu envioMenu;
	private JMenuItem altaEnvioMenuItem;
	private JMenuItem asignarEnvioMenuItem;
	private JMenuItem entregaEnvioMenuItem;
	
	//Consultas
	private JMenu consultasMenu;
	private JMenuItem consutasEnviosJMenuItem;
	
	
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
		
		// Menu envios
		envioMenu=new JMenu("Envios");
		menuBar.add(envioMenu);
		
		altaEnvioMenuItem = new JMenuItem("Alta envio");
		envioMenu.add(altaEnvioMenuItem);
		altaEnvioMenuItem.addActionListener(this);
			
		asignarEnvioMenuItem = new JMenuItem("Asignar Envio");
		envioMenu.add(asignarEnvioMenuItem);
		asignarEnvioMenuItem.addActionListener(this);
		
		entregaEnvioMenuItem = new JMenuItem("Entrega Envio");
		envioMenu.add(entregaEnvioMenuItem);
		entregaEnvioMenuItem.addActionListener(this);

		
		
		// Menu consultas
		consultasMenu=new JMenu("Consultas");
		menuBar.add(consultasMenu);
		consutasEnviosJMenuItem=new JMenuItem("Envios por tipo");
		consultasMenu.add(consutasEnviosJMenuItem);
		consutasEnviosJMenuItem.addActionListener(this);

		
		JMenu mnFicheros = new JMenu("Ficheros");
		menuBar.add(mnFicheros);
		
		JMenuItem mntmImport = new JMenuItem("Import");
		mnFicheros.add(mntmImport);
		
		JMenuItem mntmExport = new JMenuItem("Export");
		mnFicheros.add(mntmExport);
		
		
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
		else if (e.getSource()==altaEnvioMenuItem) {
			System.out.println("Alta envio");
			this.setContentPane(new AltaEnvioVista());
			setVisible(true);	
		}
		else if (e.getSource()==asignarEnvioMenuItem) {
			System.out.println("Asignar mensajero");
			this.setContentPane(new AsignarEnvioVista());
			setVisible(true);	
		}
		else if (e.getSource()==consutasEnviosJMenuItem) {
			System.out.println("Consulta envios");
			this.setContentPane(new ConsultaEnviosPorTipoVista());
			setVisible(true);	
		}
		

		
	}
	
	 

}
