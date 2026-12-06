package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JTextPane;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador.ConsultarBloqueControlador;

import java.awt.SystemColor;

import javax.swing.JButton;

public class ConsultarBloqueVista extends JPanel{


	private static final long serialVersionUID = 1L;	
	private JTextField textFieldNombreBloqueConsultar;
	
	private JButton btnNewButtonBuscarBloque;
	private JTextPane textPaneResultadoBloque;
	
	private ConsultarBloqueControlador controlador;
	
	
	
	public ConsultarBloqueVista() {
		setLayout(null);
		controlador = new ConsultarBloqueControlador(this);
		
		JLabel lblNewLabel = new JLabel("Busca un bloque por su nombre: ");
		lblNewLabel.setBounds(46, 48, 327, 14);
		add(lblNewLabel);
		
		textFieldNombreBloqueConsultar = new JTextField();
		textFieldNombreBloqueConsultar.setBounds(46, 74, 310, 20);
		add(textFieldNombreBloqueConsultar);
		textFieldNombreBloqueConsultar.setColumns(10);
		
		btnNewButtonBuscarBloque = new JButton("Buscar Bloque");
		btnNewButtonBuscarBloque.setBounds(46, 105, 171, 23);
		add(btnNewButtonBuscarBloque);
		btnNewButtonBuscarBloque.addActionListener(controlador);
		
		
		
		textPaneResultadoBloque = new JTextPane();
		textPaneResultadoBloque.setBackground(SystemColor.menu);
		textPaneResultadoBloque.setBounds(51, 144, 361, 132);
		add(textPaneResultadoBloque);
		
	}
	
	//metodos GETTER de cada elemento que recojo
	public String getNombreConsultarBloqueVista() {
		return textFieldNombreBloqueConsultar.getText();
	}
	
	//metodo resultado de la consulta que sacaré por pantalla
		public void setConsultaResultadoBloqueVista(String resultadoConsulta) {
			textPaneResultadoBloque.setText(resultadoConsulta);
		}
		
	
	public void ERROR(String mensaje) {
		JOptionPane.showMessageDialog(
				JOptionPane.getFrameForComponent(textFieldNombreBloqueConsultar), mensaje);	
		
	}

}
