package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador.ConsultarMapaControlador;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JMenuItem;
import javax.swing.JScrollBar;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;


public class ConsultarMapaVista extends JFrame {

	private JButton btnMapa;
	
	private ConsultarMapaControlador controlador;
	
	
	public ConsultarMapaVista() {
		setTitle("Todos tus mapas creados");
		getContentPane().setLayout(null);
		
		controlador=new ConsultarMapaControlador(this);
		
		JScrollBar scrollBar = new JScrollBar();
		scrollBar.setBounds(403, 48, 17, 173);
		getContentPane().add(scrollBar);
		
		btnMapa = new JButton("Mapa1");
		btnMapa.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnMapa.setBounds(66, 48, 336, 21);
		getContentPane().add(btnMapa);
		
		JButton btnNewButton = new JButton("Salir");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNewButton.setBounds(69, 210, 66, 27);
		getContentPane().add(btnNewButton);
		
		JLabel lblAquEncontrarsTodos = new JLabel("Aquí, encontrarás todos los mapas que has creado:");
		lblAquEncontrarsTodos.setBounds(71, 18, 349, 17);
		getContentPane().add(lblAquEncontrarsTodos);
		// TODO Auto-generated constructor stub
		
	}
}
