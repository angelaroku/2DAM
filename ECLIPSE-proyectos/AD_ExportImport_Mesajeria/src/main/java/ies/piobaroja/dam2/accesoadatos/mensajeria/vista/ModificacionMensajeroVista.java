package ies.piobaroja.dam2.accesoadatos.mensajeria.vista;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;


public class ModificacionMensajeroVista extends JPanel {
	
	private JTextField nombreTextField;
	private JTextField sueldoTextField;
	private JTextField codigoTextField;

	public ModificacionMensajeroVista() {
		
		setLayout(null);
		JLabel tituloLabel = new JLabel("Modificacion Menajero");
		tituloLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		tituloLabel.setBounds(132, 12, 164, 17);
		add(tituloLabel);
		
		JLabel lblCodigo = new JLabel("Codigo:");
		lblCodigo.setBounds(57, 60, 60, 17);
		add(lblCodigo);
		
		codigoTextField = new JTextField();
		codigoTextField.setBounds(120, 56, 114, 21);
		add(codigoTextField);
		codigoTextField.setColumns(10);
	
		JLabel nombreLabel = new JLabel("Nombre:");
		nombreLabel.setBounds(57, 89, 60, 17);
		add(nombreLabel);
		
		nombreTextField = new JTextField();
		nombreTextField.setBounds(120, 87, 114, 21);
		add(nombreTextField);
		nombreTextField.setColumns(10);
		
		JLabel sueldoLabel = new JLabel("Sueldo:");
		sueldoLabel.setBounds(57, 122, 60, 17);
		add(sueldoLabel);
		
		sueldoTextField = new JTextField();
		sueldoTextField.setBounds(120, 120, 114, 21);
		add(sueldoTextField);
		sueldoTextField.setColumns(10);
		
		
		
		JButton modifButton = new JButton("Modificar");
		modifButton.setBounds(120, 153, 105, 27);
		add(modifButton);
		

	}
	
	private void clear() {
		codigoTextField.setText("");
		sueldoTextField.setText("");
		nombreTextField.setText("");
	}
}
