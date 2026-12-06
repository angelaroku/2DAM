package ies.piobaroja.dam2.accesoadatos.mensajeria.vista;

import javax.swing.JPanel;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JTextField;

import ies.piobaroja.dam2.accesoadatos.mensajeria.controlador.BajaMensajeroControlador;

public class BajaMensajeroVista extends JPanel{
	

	private JTextField codigoTextField;
	private BajaMensajeroControlador controlador;
	
	
	public BajaMensajeroVista() {
		setLayout(null);
		controlador=new BajaMensajeroControlador(this);
		
		
		JLabel tituloLabel = new JLabel("Baja Menajero");
		tituloLabel.setFont(new Font("Dialog", Font.BOLD, 14));
		tituloLabel.setBounds(120, 23, 139, 17);
		add(tituloLabel);
		
		JButton bajaButton = new JButton("Baja");
		bajaButton.setBounds(113, 115, 105, 27);
		add(bajaButton);
		bajaButton.addActionListener(controlador);
		
		JLabel codigoLabel = new JLabel("Codigo:");
		codigoLabel.setBounds(57, 61, 60, 17);
		add(codigoLabel);
		
		codigoTextField = new JTextField();
		codigoTextField.setBounds(113, 59, 114, 21);
		add(codigoTextField);
		codigoTextField.setColumns(10);
		
	}
	
	public void OK() {
		JOptionPane.showMessageDialog(
				JOptionPane.getFrameForComponent(codigoTextField), "Baja correcta");		

	}
	
	public void error(String mensaje) {
		JOptionPane.showMessageDialog(
				JOptionPane.getFrameForComponent(codigoTextField), mensaje);		
	}
	
	public String getCodigo() {
		return codigoTextField.getText();
	}
	
	public void resetCodigo() {
		codigoTextField.setText("");
	}
}
