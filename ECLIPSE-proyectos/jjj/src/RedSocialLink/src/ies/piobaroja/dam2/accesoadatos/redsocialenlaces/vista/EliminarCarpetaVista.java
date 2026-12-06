package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;

public class EliminarCarpetaVista  extends JPanel {
	public EliminarCarpetaVista() {
		setLayout(null);
		
		JLabel lblNewLabelIndicacion1 = new JLabel("Aquí podrás eliminar carpetas por su nombre");
		lblNewLabelIndicacion1.setBounds(116, 26, 223, 14);
		add(lblNewLabelIndicacion1);
		
		JLabel lblNewLabelNombreCarpeta = new JLabel("Nombre Carpeta:");
		lblNewLabelNombreCarpeta.setBounds(36, 64, 128, 14);
		add(lblNewLabelNombreCarpeta);
		
		textFieldNombreCarpeta = new JTextField();
		textFieldNombreCarpeta.setBounds(142, 61, 223, 20);
		add(textFieldNombreCarpeta);
		textFieldNombreCarpeta.setColumns(10);
		
		JButton btnNewButtonEliminarCarpeta = new JButton("Eliminar Carpeta");
		btnNewButtonEliminarCarpeta.setBounds(36, 103, 209, 23);
		add(btnNewButtonEliminarCarpeta);
	}
	
	private static final long serialVersionUID = 1L;
	private JTextField textFieldNombreCarpeta;

}
