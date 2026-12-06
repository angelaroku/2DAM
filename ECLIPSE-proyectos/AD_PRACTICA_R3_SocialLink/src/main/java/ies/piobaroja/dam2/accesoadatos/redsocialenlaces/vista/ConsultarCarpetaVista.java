package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JTextPane;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador.ConsultarCarpetaControlador;

import java.awt.SystemColor;

public class ConsultarCarpetaVista  extends JPanel {
	private static final long serialVersionUID = 1L;
	private JTextField textFieldNombreCarpetaConsultar;
	
	private JButton btnNewButtonBuscarCarpeta;
	private JTextPane textPaneResultadoConsulta;
	
	private ConsultarCarpetaControlador controlador;
	
	public ConsultarCarpetaVista() {
		setLayout(null);
		controlador = new ConsultarCarpetaControlador(this);
		
		JLabel lblIndicaciones1 = new JLabel("Aqui podrás buscar tus carpetas por su nombre: ");
		lblIndicaciones1.setBounds(83, 30, 287, 14);
		add(lblIndicaciones1);
		
		JLabel lblNewLabelNombreCarpeta = new JLabel("Nombre de la Carpeta:");
		lblNewLabelNombreCarpeta.setBounds(51, 68, 135, 14);
		add(lblNewLabelNombreCarpeta);
		
		textFieldNombreCarpetaConsultar = new JTextField();
		textFieldNombreCarpetaConsultar.setBounds(186, 65, 203, 20);
		add(textFieldNombreCarpetaConsultar);
		textFieldNombreCarpetaConsultar.setColumns(10);
		
		btnNewButtonBuscarCarpeta = new JButton("Buscar Carpeta");
		btnNewButtonBuscarCarpeta.setBounds(51, 110, 182, 23);
		add(btnNewButtonBuscarCarpeta);
		btnNewButtonBuscarCarpeta.addActionListener(controlador);
		
		textPaneResultadoConsulta = new JTextPane();
		textPaneResultadoConsulta.setBackground(SystemColor.menu);
		textPaneResultadoConsulta.setBounds(51, 144, 361, 132);
		add(textPaneResultadoConsulta);
	}
	

	//metodos GETTER de cada elemento que recojo
	public String getNombreConsultarCarpetaVista() {
		return textFieldNombreCarpetaConsultar.getText();
	}
	
	//metodo resultado de la consulta que sacaré por pantalla
	public void setConsultaResultadoCarpetaVista(String resultadoConsulta) {
		textPaneResultadoConsulta.setText(resultadoConsulta);
	}
	
	
	public void ERROR(String mensaje) {
		// TODO Auto-generated method stub

		JOptionPane.showMessageDialog(
				JOptionPane.getFrameForComponent(textFieldNombreCarpetaConsultar), mensaje);	
		
	}
}
