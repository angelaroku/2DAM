package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;

public class ConsultarBloqueVista extends JPanel{


	private static final long serialVersionUID = 1L;	
	private JTextField textField;
	//private ConsultarBloqueControlador controlador;
	
	
	public ConsultarBloqueVista() {
		setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Busca un bloque por su nombre: ");
		lblNewLabel.setBounds(46, 48, 327, 14);
		add(lblNewLabel);
		
		textField = new JTextField();
		textField.setBounds(46, 74, 310, 20);
		add(textField);
		textField.setColumns(10);
		
		JButton btnNewButton = new JButton("Buscar Bloque");
		btnNewButton.setBounds(46, 105, 171, 23);
		add(btnNewButton);
	}
	
	public void ERROR(String mensaje) {
		// TODO Auto-generated method stub
		JOptionPane.showMessageDialog(
				JOptionPane.getFrameForComponent(textField), mensaje);	
		
	}


}
