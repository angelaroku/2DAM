package ies.piobaroja.dam2.accesoadatos.redsocialenlaces;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.ConsultarBloqueVista;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.ConsultarCarpetaVista;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.ConsultarMapaVista;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.CrearBloqueVista;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.CrearCarpetaVista;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.CrearMapaVista;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.EliminarBloqueVista;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.EliminarCarpetaVista;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.EliminarMapaVista;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.ModificarBloqueVista;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.ModificarCarpetaVista;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.ModificarMapaVista;

import javax.swing.JMenu;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.TextField;

public class MenuGenColecciones extends JFrame implements ActionListener{
	
	private static final long serialVersionUID = 1L;
	
	private JMenuItem  mntmCrearMapa;
	private JMenuItem mntmEliminarMapa;
	private JMenuItem mntmModificarMapa;
	private JMenuItem mntmConsultarMapa;
	
	private JMenuItem mntmCrearBloque;
	private JMenuItem mntmEliminarBloque;
	private JMenuItem mntmModificarBloque;
	private JMenuItem mntmConsultarBloque;
	
	private JMenuItem mntmCrearCarpeta;
	private JMenuItem mntmEliminarCarpeta;
	private JMenuItem mntmModificarCarpeta;
	private JMenuItem mntmConsultarCarpeta;
	private JMenu mnNewMenu;
	
	
	public MenuGenColecciones() {
		
		setTitle("Biblioteca Propia");
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		
		JMenu mnBloques = new JMenu("Bloques");
		menuBar.add(mnBloques);
		
		mntmCrearBloque = new JMenuItem("Crear Bloque");
		mnBloques.add(mntmCrearBloque);
		mntmCrearBloque.addActionListener(this);
		mntmEliminarBloque = new JMenuItem("Eliminar Bloque");
		mnBloques.add(mntmEliminarBloque);
		mntmEliminarBloque.addActionListener(this);
		mntmModificarBloque = new JMenuItem("Modificar Bloque");
		mnBloques.add(mntmModificarBloque);
		mntmModificarBloque.addActionListener(this);
		mntmConsultarBloque = new JMenuItem("Consultar Bloque");
		mnBloques.add(mntmConsultarBloque);
		mntmConsultarBloque.addActionListener(this);
	
		
		
		JMenu mnCarpetas = new JMenu("Carpetas");
		menuBar.add(mnCarpetas);
		
		mntmCrearCarpeta = new JMenuItem("Crear Carpeta");
		mnCarpetas.add(mntmCrearCarpeta);
		mntmCrearCarpeta.addActionListener(this);
		mntmEliminarCarpeta = new JMenuItem("Eliminar Carpeta");
		mnCarpetas.add(mntmEliminarCarpeta);
		mntmEliminarCarpeta.addActionListener(this);
		mntmModificarCarpeta = new JMenuItem("Modificar Carpeta");
		mnCarpetas.add(mntmModificarCarpeta);
		mntmModificarCarpeta.addActionListener(this);
		mntmConsultarCarpeta = new JMenuItem("Consultar Carpeta");
		mnCarpetas.add(mntmConsultarCarpeta);
		mntmConsultarCarpeta.addActionListener(this);
		
		
		
		JMenu mnMapas = new JMenu("Mapas");
		menuBar.add(mnMapas);
	
		mntmCrearMapa = new JMenuItem("Crear Mapa");
		mnMapas.add(mntmCrearMapa);
		mntmCrearMapa.addActionListener(this);
		mntmEliminarMapa = new JMenuItem("Eliminar Mapa");
		mnMapas.add(mntmEliminarMapa);
		mntmEliminarMapa.addActionListener(this);
		mntmModificarMapa = new JMenuItem("Modificar Mapa");
		mnMapas.add(mntmModificarMapa);
		mntmModificarMapa.addActionListener(this);
		mntmConsultarMapa = new JMenuItem("Consultar Mapa");
		mnMapas.add(mntmConsultarMapa);
		
		JMenu mnImportarDatos = new JMenu("Importar Datos");
		menuBar.add(mnImportarDatos);
		
		mnNewMenu = new JMenu("Exportar Datos");
		menuBar.add(mnNewMenu);
		mntmConsultarMapa.addActionListener(this);
		getContentPane().setLayout(null);
		
		JLabel lblNewLabelIndicaciones = new JLabel("Las opciones avanzadas aún no estan disponibles");
		lblNewLabelIndicaciones.setBounds(152, 359, 333, 14);
		lblNewLabelIndicaciones.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 12));
		getContentPane().add(lblNewLabelIndicaciones);

		
	}


	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		//Opciones Bloques
		
		if (e.getSource()==mntmCrearBloque) {
			System.out.println("Pantalla para crear Bloque");
			this.setContentPane(new CrearBloqueVista());
			setVisible(true);
		}
		else if (e.getSource()==mntmEliminarBloque) {
			System.out.println("Pantalla para eliminar Bloque");
			this.setContentPane(new EliminarBloqueVista());
			setVisible(true);
		}
		else if (e.getSource()==mntmModificarBloque) {
			System.out.println("Pantalla para modificar Bloque");
			this.setContentPane(new ModificarBloqueVista());
			setVisible(true);			
		}
		else if (e.getSource()==mntmConsultarBloque) { 
			System.out.println("Pantalla para consultar Bloque");
			this.setContentPane(new ConsultarBloqueVista());
			setVisible(true);	
		}
		
		//Opciones Carpetas
			
			if (e.getSource()==mntmCrearCarpeta) {
				System.out.println("Pantalla para crear una Carpeta");
				this.setContentPane(new CrearCarpetaVista());
				setVisible(true);
			}
			else if (e.getSource()==mntmEliminarCarpeta) {
				System.out.println("Pantalla para eliminar una Carpeta");
				this.setContentPane(new EliminarCarpetaVista());
				setVisible(true);
			}
			else if (e.getSource()==mntmModificarCarpeta) {
				System.out.println("Pantalla para modificar una Carpeta");
				this.setContentPane(new ModificarCarpetaVista());
				setVisible(true);			
			}
			else if (e.getSource()==mntmConsultarCarpeta) { 
				System.out.println("Pantalla para consultar una Carpeta");
				this.setContentPane(new ConsultarCarpetaVista());
				setVisible(true);	
			}


		//Opciones Mapa
		if (e.getSource()==mntmCrearMapa) {
			System.out.println("Pantalla para crear Mapa");
			this.setContentPane(new CrearMapaVista());
			setVisible(true);
		}
		else if (e.getSource()==mntmEliminarMapa) {
			System.out.println("Pantalla para eliminar Mapa");
			this.setContentPane(new EliminarMapaVista());
			setVisible(true);
		}
		else if (e.getSource()==mntmModificarMapa) {
			System.out.println("Pantalla para modificar Mapa");
			this.setContentPane(new ModificarMapaVista());
			setVisible(true);			
		}
		else if (e.getSource()==mntmConsultarMapa) { 
			System.out.println("Pantalla para consultar Mapa");
			this.setContentPane(new ConsultarMapaVista());
			setVisible(true);		
			
		}
	}
	}
	
