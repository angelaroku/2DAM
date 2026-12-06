package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Font;

public class ModificarMapaVista extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField textField;

	public ModificarMapaVista() {
		setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Nombre Mapa:");
		lblNewLabel.setBounds(48, 52, 95, 14);
		add(lblNewLabel);
		
		textField = new JTextField();
		textField.setBounds(141, 49, 212, 20);
		add(textField);
		textField.setColumns(10);

		
		JLabel lblNewLabel_1 = new JLabel("Opciones avanzadas de edición de mapas");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 11));
		lblNewLabel_1.setBounds(48, 137, 320, 14);
		add(lblNewLabel_1);
		
		JButton btnNewButtonAgregarSeccion = new JButton("Agregar Seccion");
		btnNewButtonAgregarSeccion.setBounds(47, 162, 179, 23);
		add(btnNewButtonAgregarSeccion);
		
		JButton btnNewButtonAgregarUnion = new JButton("Agregar Union");
		btnNewButtonAgregarUnion.setBounds(47, 187, 179, 23);
		add(btnNewButtonAgregarUnion);
		
		JButton btnNewButtonEnlazarBloque = new JButton("Enlazar Bloque");
		btnNewButtonEnlazarBloque.setBounds(47, 239, 179, 23);
		add(btnNewButtonEnlazarBloque);
		
		JButton btnNewButtonAgregarTexto = new JButton("Agregar Texto");
		btnNewButtonAgregarTexto.setBounds(47, 214, 179, 23);
		add(btnNewButtonAgregarTexto);
		
		JButton btnNewButtonEliminarSeccion = new JButton("Eliminar Seccion");
		btnNewButtonEliminarSeccion.setBounds(236, 162, 164, 23);
		add(btnNewButtonEliminarSeccion);
		
		JButton btnNewButtonEliminarUnion = new JButton("Eliminar Union");
		btnNewButtonEliminarUnion.setBounds(236, 187, 164, 23);
		add(btnNewButtonEliminarUnion);
		
		JButton btnNewButtonEliminarTexto = new JButton("Eliminar Texto");
		btnNewButtonEliminarTexto.setBounds(236, 214, 164, 23);
		add(btnNewButtonEliminarTexto);
		
		JButton btnNewButtonDesenlazarBloque = new JButton("Desenlazar Bloque");
		btnNewButtonDesenlazarBloque.setBounds(236, 239, 164, 23);
		add(btnNewButtonDesenlazarBloque);
		
		JLabel lblNewLabelIndicacion1 = new JLabel("Aquí podrás modificar tus mapas ya creados");
		lblNewLabelIndicacion1.setBounds(134, 11, 306, 14);
		add(lblNewLabelIndicacion1);
		
		JButton btnNewButtonModificarMapa = new JButton("Modificar Mapa");
		btnNewButtonModificarMapa.setBounds(48, 88, 189, 23);
		add(btnNewButtonModificarMapa);
		// TODO Auto-generated constructor stub
	}

}
