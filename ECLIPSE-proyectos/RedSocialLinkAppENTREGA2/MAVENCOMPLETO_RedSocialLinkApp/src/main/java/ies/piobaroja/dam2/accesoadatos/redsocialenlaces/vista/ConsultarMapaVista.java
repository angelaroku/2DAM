package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista;

import javax.swing.JButton;
import javax.swing.JPanel;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador.ConsultarMapaControlador;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;



public class ConsultarMapaVista extends JPanel{
	
	private static final long serialVersionUID = 1L;
	private ConsultarMapaControlador controlador;
	private JTextField textField;
	
	
	public ConsultarMapaVista() {
		setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Busca tu mapa por su nombre:");
		lblNewLabel.setBounds(47, 42, 178, 14);
		add(lblNewLabel);
		
		textField = new JTextField();
		textField.setBounds(47, 67, 299, 20);
		add(textField);
		textField.setColumns(10);
		
		JButton btnNewButton = new JButton("Buscar mapa");
		btnNewButton.setBounds(47, 94, 153, 23);
		add(btnNewButton);
		btnNewButton.addActionListener(controlador);
	}


	public void ERROR(String mensaje) {
		// TODO Auto-generated method stub
		JOptionPane.showMessageDialog(
				JOptionPane.getFrameForComponent(textField), mensaje);		
		
	}
	
}

