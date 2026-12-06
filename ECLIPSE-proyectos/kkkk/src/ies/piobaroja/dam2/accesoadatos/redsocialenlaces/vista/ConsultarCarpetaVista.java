package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;

public class ConsultarCarpetaVista  extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField textField;
	
	public ConsultarCarpetaVista() {
		setLayout(null);
		
		JLabel lblIndicaciones1 = new JLabel("Aqui podrás buscar tus carpetas por su nombre: ");
		lblIndicaciones1.setBounds(83, 30, 287, 14);
		add(lblIndicaciones1);
		
		JLabel lblNewLabelNombreCarpeta = new JLabel("Nombre de la Carpeta:");
		lblNewLabelNombreCarpeta.setBounds(51, 68, 135, 14);
		add(lblNewLabelNombreCarpeta);
		
		textField = new JTextField();
		textField.setBounds(186, 65, 203, 20);
		add(textField);
		textField.setColumns(10);
		
		JButton btnNewButtonBuscarCarpeta = new JButton("Buscar Carpeta");
		btnNewButtonBuscarCarpeta.setBounds(51, 110, 182, 23);
		add(btnNewButtonBuscarCarpeta);
	}
	
	
	
	public void ERROR(String mensaje) {
		// TODO Auto-generated method stub

		JOptionPane.showMessageDialog(
				JOptionPane.getFrameForComponent(textField), mensaje);	
		
	}

}
