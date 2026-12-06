package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;

import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JEditorPane;

public class ModificarBloqueVista extends JPanel{
	

	private static final long serialVersionUID = 1L;
	private JTextField textFieldNombreBloque;
	private JTextField textFieldEditNombreBloque;
	//private ModificarBloqueControlador controlador;

	
	
	public ModificarBloqueVista() {
		setLayout(null);
		
		JLabel lblNewLabelIndicacion1 = new JLabel("Aquí podrás editar tus bloques");
		lblNewLabelIndicacion1.setBounds(145, 24, 196, 14);
		add(lblNewLabelIndicacion1);
		

		JLabel lblNewLabelIndicaciones2 = new JLabel("Primero encontremos tu bloque");
		lblNewLabelIndicaciones2.setBounds(37, 60, 404, 14);
		add(lblNewLabelIndicaciones2);
		
		JLabel lblNewLabelNombreBloque = new JLabel("Nombre Bloque:");
		lblNewLabelNombreBloque.setBounds(37, 83, 196, 14);
		add(lblNewLabelNombreBloque);
		
		textFieldNombreBloque = new JTextField();
		textFieldNombreBloque.setBounds(145, 80, 181, 20);
		add(textFieldNombreBloque);
		textFieldNombreBloque.setColumns(10);
		

		JButton btnNewButtonBuscarBloque = new JButton("Buscar Bloque");
		btnNewButtonBuscarBloque.setBounds(347, 79, 173, 23);
		add(btnNewButtonBuscarBloque);
		
		

		JLabel lblNewLabelEditarNombreBloque = new JLabel("Editar Nombre Bloque:");
		lblNewLabelEditarNombreBloque.setBounds(37, 178, 142, 14);
		add(lblNewLabelEditarNombreBloque);

		textFieldEditNombreBloque = new JTextField();
		textFieldEditNombreBloque.setBounds(179, 175, 227, 20);
		add(textFieldEditNombreBloque);
		textFieldEditNombreBloque.setColumns(10);
		
		
		JLabel lblNewLabelEditarEnlaces = new JLabel("Editar Enlaces: ");
		lblNewLabelEditarEnlaces.setBounds(37, 203, 126, 14);
		add(lblNewLabelEditarEnlaces);
		

		JTextField textFieldEnlaceEdit1 = new JTextField();
		textFieldEnlaceEdit1.setBackground(new Color(176, 224, 230));
		textFieldEnlaceEdit1.setBounds(64, 260, 102, 20);
		add(textFieldEnlaceEdit1);
		textFieldEnlaceEdit1.setColumns(10);
		
		JTextField textFieldEnlaceEdit2 = new JTextField();
		textFieldEnlaceEdit2.setBackground(new Color(176, 224, 230));
		textFieldEnlaceEdit2.setBounds(184, 260, 96, 20);
		add(textFieldEnlaceEdit2);
		textFieldEnlaceEdit2.setColumns(10);
		
		JTextField textFieldEnlaceEdit3 = new JTextField();
		textFieldEnlaceEdit3.setBackground(new Color(176, 224, 230));
		textFieldEnlaceEdit3.setBounds(290, 260, 96, 20);
		add(textFieldEnlaceEdit3);
		textFieldEnlaceEdit3.setColumns(10);
		
		JTextField textFieldEnlaceEdit4 = new JTextField();
		textFieldEnlaceEdit4.setBackground(new Color(176, 224, 230));
		textFieldEnlaceEdit4.setBounds(406, 260, 102, 20);
		add(textFieldEnlaceEdit4);
		textFieldEnlaceEdit4.setColumns(10);
		
		JTextField textFieldEnlaceEdit5 = new JTextField();
		textFieldEnlaceEdit5.setBackground(new Color(176, 224, 230));
		textFieldEnlaceEdit5.setBounds(63, 302, 103, 20);
		add(textFieldEnlaceEdit5);
		textFieldEnlaceEdit5.setColumns(10);
		
		JTextField textFieldEnlaceEdit6 = new JTextField();
		textFieldEnlaceEdit6.setBackground(new Color(176, 224, 230));
		textFieldEnlaceEdit6.setBounds(184, 302, 96, 20);
		add(textFieldEnlaceEdit6);
		textFieldEnlaceEdit6.setColumns(10);
		
		JTextField textFieldEnlaceEdit7 = new JTextField();
		textFieldEnlaceEdit7.setBackground(new Color(176, 224, 230));
		textFieldEnlaceEdit7.setBounds(290, 302, 96, 20);
		add(textFieldEnlaceEdit7);
		textFieldEnlaceEdit7.setColumns(10);
		
		JTextField textFieldEnlaceEdit8 = new JTextField();
		textFieldEnlaceEdit8.setBackground(new Color(176, 224, 230));
		textFieldEnlaceEdit8.setBounds(406, 302, 102, 20);
		add(textFieldEnlaceEdit8);
		textFieldEnlaceEdit8.setColumns(10);
		
		JTextField textFieldEnlaceEdit9 = new JTextField();
		textFieldEnlaceEdit9.setBackground(new Color(176, 224, 230));
		textFieldEnlaceEdit9.setBounds(184, 343, 96, 20);
		add(textFieldEnlaceEdit9);
		textFieldEnlaceEdit9.setColumns(10);
		
		JTextField textFieldEnlaceEdit10 = new JTextField();
		textFieldEnlaceEdit10.setBackground(new Color(176, 224, 230));
		textFieldEnlaceEdit10.setBounds(290, 343, 96, 20);
		add(textFieldEnlaceEdit10);
		textFieldEnlaceEdit10.setColumns(10);
		
		
		JEditorPane editorPane = new JEditorPane();
		editorPane.setBackground(new Color(70, 130, 180));
		editorPane.setBounds(37, 228, 496, 150);
		add(editorPane);
		
		JButton btnNewButtonModificarBloque = new JButton("Modificar Bloque");
		btnNewButtonModificarBloque.setBounds(184, 389, 212, 23);
		add(btnNewButtonModificarBloque);
	}

}
