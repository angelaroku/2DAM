package ies.piobaroja.dam2.accesoadatos.mensajeria.vista;

import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import ies.piobaroja.dam2.accesoadatos.mensajeria.controlador.ConsultaMensajeroControlador;

import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ConsultaMensajeroVista  extends JPanel{
	
	private JTextField codigoTextField;
	private ConsultaMensajeroControlador controlador;
	private JLabel nombreLabel;
	private JLabel sueldoLabel;
	private JLabel lblNumeroDeEnvios;
	private JLabel lblEstado;
	
	public ConsultaMensajeroVista() {
		
		setLayout(null);
		controlador=new ConsultaMensajeroControlador(this);
		
		JLabel tituloLabel = new JLabel("Consulta Menajero");
		tituloLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		tituloLabel.setBounds(86, 12, 201, 17);
		add(tituloLabel);
		
		JLabel codigoLabel = new JLabel("Codigo:");
		codigoLabel.setBounds(38, 41, 60, 17);
		add(codigoLabel);
		
		codigoTextField = new JTextField();
		codigoTextField.setBounds(96, 39, 114, 21);
		add(codigoTextField);
		codigoTextField.setColumns(10);
		
		JButton btnConsulta = new JButton("Consulta");
		btnConsulta.setBounds(106, 83, 105, 27);
		add(btnConsulta);
		btnConsulta.addActionListener(controlador);
		
		
		nombreLabel = new JLabel("Nombre a mostrar");
		nombreLabel.setBounds(38, 135, 154, 18);
		add(nombreLabel);
		
		sueldoLabel = new JLabel("Sueldo a mostrar ...");
		sueldoLabel.setBounds(38, 173, 137, 17);
		add(sueldoLabel);
		
		lblNumeroDeEnvios = new JLabel("Numero de envios actuales");
		lblNumeroDeEnvios.setBounds(38, 212, 185, 17);
		add(lblNumeroDeEnvios);
		
		lblEstado = new JLabel("Estado ");
		lblEstado.setBounds(38, 252, 60, 17);
		add(lblEstado);
		
		
	}
	
	public String getCodigo() {
		return codigoTextField.getText();
	}
	
	public void OK() {
		JOptionPane.showMessageDialog(
				JOptionPane.getFrameForComponent(codigoTextField), "Consult correcta");		

	}
	
	public void error(String mensaje) {
		JOptionPane.showMessageDialog(
				JOptionPane.getFrameForComponent(codigoTextField), mensaje);		
	}
	
	public void setNombre(String nombre) {
		nombreLabel.setText("Nombre: "+nombre);
	}
	
	public void setSueldo(Double sueldo) {
		sueldoLabel.setText("Sueldo: "+Double.toString(sueldo));
	}
	
	public void setNumMaxEnvios(int envios) {
		lblNumeroDeEnvios.setText("Envios:"+Integer.toString(envios));
	}
	
	

}
