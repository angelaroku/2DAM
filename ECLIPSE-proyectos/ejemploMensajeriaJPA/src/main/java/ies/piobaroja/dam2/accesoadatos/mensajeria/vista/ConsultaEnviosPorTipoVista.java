package ies.piobaroja.dam2.accesoadatos.mensajeria.vista;

import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.UIManager;

import ies.piobaroja.dam2.accesoadatos.mensajeria.controlador.ConsultaEnviosPorTipoControlador;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

public class ConsultaEnviosPorTipoVista extends JPanel {
	
	private JRadioButton rdbtnEnEspera;
	private JRadioButton rdbtnAsignado;
	private JRadioButton rdbtnTermiando;
	private ConsultaEnviosPorTipoControlador controlador;
	
	
	
	public ConsultaEnviosPorTipoVista() {
		setForeground(UIManager.getColor("Button.background"));
		setLayout(null);
		controlador=new ConsultaEnviosPorTipoControlador(this);
		
		ConsultaEnviosPorTipoControlador controlador
			=new ConsultaEnviosPorTipoControlador(this);
	
		JLabel titulo = new JLabel("ENVIOS EN ESPERA");
		titulo.setBounds(118, 5, 260, 22);
		titulo.setFont(new Font("Dialog", Font.BOLD, 18));
		add(titulo);
		
		
		rdbtnEnEspera = new JRadioButton("EN_ESPERA");
		rdbtnEnEspera.setBounds(33, 35, 127, 25);
		add(rdbtnEnEspera);
		
		rdbtnAsignado = new JRadioButton("ASIGNADO");
		rdbtnAsignado.setBounds(184, 35, 113, 25);
		add(rdbtnAsignado);
		
		rdbtnTermiando = new JRadioButton("TERMINADO");
		rdbtnTermiando.setBounds(313, 35, 113, 25);
		add(rdbtnTermiando);
		
		ButtonGroup bgTipoEnvio=new ButtonGroup();
		bgTipoEnvio.add(rdbtnEnEspera);
		bgTipoEnvio.add(rdbtnAsignado);
		bgTipoEnvio.add(rdbtnTermiando);


		//Cartas
		JLabel cartasLabel = new JLabel("Cartas");
		cartasLabel.setFont(new Font("Tahoma", Font.PLAIN, 15));
		cartasLabel.setBounds(10, 96, 80, 14);
		add(cartasLabel);
		
		//Paquetes
		JLabel paquetesLabel = new JLabel("Paquetes");
		paquetesLabel.setFont(new Font("Tahoma", Font.PLAIN, 15));
		paquetesLabel.setBounds(10, 219, 80, 14);
		add(paquetesLabel);
		
		JButton btnConsultar = new JButton("Consultar");
		btnConsultar.setBounds(168, 68, 105, 27);
		add(btnConsultar);
		btnConsultar.addActionListener(controlador);
	}
	
	public void setTablaCartas(String[][] cartas) {
		final String[] cabeceraTabla= {"Codigo","Fecha","Origen", 
				"Destino","Precio"};			
		JTable tablaCartas=new JTable(cartas,cabeceraTabla) {
			// Se hacen las celdas no editables.
			public boolean isCellEditable(int row, int column) {
		            return false;
		         }
		};
		tablaCartas.setGridColor(Color.BLACK);	
		JScrollPane scrollPane = new JScrollPane(tablaCartas);
		scrollPane.setBounds(10, 122, 388, 85);
		add(scrollPane);

	}
	
	public int getTipo() {
		return rdbtnEnEspera.isSelected()?0:
			(rdbtnAsignado.isSelected()?1:2);	
		
	}
	
	public void setTablaPaquete(String[][] paquetes) {
		final String[] cabeceraPaqueteTabla= {"Codigo","Fecha","Origen", 
				"Destino","Peso","PrecioKilo"};
		JTable tablaPaquete=new JTable(paquetes,cabeceraPaqueteTabla) {
			// Se hacen las celdas no editables.
			public boolean isCellEditable(int row, int column) {
		            return false;
		         }
		};
		
		JScrollPane scrollPane_1 = new JScrollPane(tablaPaquete);
		scrollPane_1.setBounds(12, 245, 388, 85);
		add(scrollPane_1);
		
	}
}