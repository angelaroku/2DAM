package ies.piobaroja.dam2.accesoadatos.mensajeria.vista;

import javax.swing.JPanel;
import javax.swing.JTextField;

import ies.piobaroja.dam2.accesoadatos.mensajeria.controlador.AltaMensajeroControlador;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;

public class AltaMensajeroVista extends JPanel{
	
	private JTextField nombreTextField;
	private JTextField sueldoTextField;
	private AltaMensajeroControlador controlador;
	
	
	public AltaMensajeroVista() {
		setLayout(null);
		controlador=new AltaMensajeroControlador(this);
		
		JLabel lblAltaMensajero = new JLabel("Alta Mensajero");
		lblAltaMensajero.setBounds(161, 34, 121, 23);
		lblAltaMensajero.setFont(new Font("Dialog", Font.BOLD, 16));
		add(lblAltaMensajero);
		
		JLabel nombreLabel = new JLabel("Nombre:");
		nombreLabel.setBounds(115, 94, 52, 17);
		add(nombreLabel);
		
		nombreTextField = new JTextField();
		nombreTextField.setBounds(185, 92, 114, 21);
		add(nombreTextField);
		nombreTextField.setColumns(10);
		
		JLabel sueldoLabel = new JLabel("Sueldo:");
		sueldoLabel.setBounds(123, 147, 44, 17);
		add(sueldoLabel);
		
		sueldoTextField = new JTextField();
		sueldoTextField.setBounds(185, 145, 114, 21);
		add(sueldoTextField);
		sueldoTextField.setColumns(10);
		
		JButton altaButton = new JButton("Alta");
		altaButton.setBounds(185, 199, 58, 27);
		add(altaButton);
		altaButton.addActionListener(controlador);

	}
	
	public String getNombre() {
		return nombreTextField.getText();
	}
	
	public String getSueldo() {
		return sueldoTextField.getText();
	}
	
	public void OK() {
		JOptionPane.showMessageDialog(
				JOptionPane.getFrameForComponent(nombreTextField), "Alta correcta");		

	}
	
	public void error(String mensaje) {
		JOptionPane.showMessageDialog(
				JOptionPane.getFrameForComponent(nombreTextField), mensaje);		
	}

}
