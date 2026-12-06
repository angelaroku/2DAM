package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;

public class EliminarBloqueVista extends JPanel{
	
	private static final long serialVersionUID = 1L;	
	private JTextField textFieldNombreBloque;
	//private EliminarBloqueControlador controlador;

	public EliminarBloqueVista() {
		setLayout(null);
		
		JLabel lblNewLabelIndicacion1 = new JLabel("Para eliminar un bloque escriba el nombre de este");
		lblNewLabelIndicacion1.setBounds(101, 42, 277, 14);
		add(lblNewLabelIndicacion1);
		
		JLabel lblNewLabelNombreBloque = new JLabel("Nombre Bloque:");
		lblNewLabelNombreBloque.setBounds(50, 77, 107, 14);
		add(lblNewLabelNombreBloque);
		
		textFieldNombreBloque = new JTextField();
		textFieldNombreBloque.setBounds(146, 74, 193, 20);
		add(textFieldNombreBloque);
		textFieldNombreBloque.setColumns(10);
		
		JButton btnNewButtonEliminarBloque = new JButton("Eliminar Bloque");
		btnNewButtonEliminarBloque.setBounds(50, 116, 193, 23);
		add(btnNewButtonEliminarBloque);
	}
}
