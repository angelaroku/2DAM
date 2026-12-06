package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista;

import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JEditorPane;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import java.awt.Font;

public class ModificarCarpetaVista  extends JPanel {

	private static final long serialVersionUID = 1L;
	
	public ModificarCarpetaVista() {
		setLayout(null);

		JLabel lblNewLabelIndicaciones1 = new JLabel("Aqui podrás modificar carpetas que ya hayas creado");
		lblNewLabelIndicaciones1.setBounds(80, 37, 360, 14);
		add(lblNewLabelIndicaciones1);
		
		JLabel lblNewLabelEditNombreCarpeta = new JLabel("Nombre Carpeta:");
		lblNewLabelEditNombreCarpeta.setBounds(56, 66, 83, 14);
		add(lblNewLabelEditNombreCarpeta);
		
		JTextField textFieldEditNombreCarpeta = new JTextField();
		textFieldEditNombreCarpeta.setBounds(163, 62, 225, 20);
		add(textFieldEditNombreCarpeta);
		textFieldEditNombreCarpeta.setColumns(10);
		
		JRadioButton rdbtnNewRadioButtonEditRojo = new JRadioButton("Rojo");
		rdbtnNewRadioButtonEditRojo.setBounds(56, 166, 86, 23);
		add(rdbtnNewRadioButtonEditRojo);
		
		JRadioButton rdbtnNewRadioButtonEditVerde = new JRadioButton("Verde");
		rdbtnNewRadioButtonEditVerde.setBounds(184, 166, 83, 23);
		add(rdbtnNewRadioButtonEditVerde);
		
		JRadioButton rdbtnNewRadioButtonEditAzul = new JRadioButton("Azul");
		rdbtnNewRadioButtonEditAzul.setBounds(318, 166, 86, 23);
		add(rdbtnNewRadioButtonEditAzul);
		
		JLabel lblNewLabelElegirColor = new JLabel("Opciones avanzadas (Elige un color para tu carpeta:)");
		lblNewLabelElegirColor.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 11));
		lblNewLabelElegirColor.setBounds(56, 150, 332, 14);
		add(lblNewLabelElegirColor);
		
		JEditorPane editorPaneColorRojo = new JEditorPane();
		editorPaneColorRojo.setBackground(new Color(220, 20, 60));
		editorPaneColorRojo.setBounds(56, 196, 86, 20);
		add(editorPaneColorRojo);
		
		JEditorPane editorPaneColorVerde = new JEditorPane();
		editorPaneColorVerde.setBackground(new Color(154, 205, 50));
		editorPaneColorVerde.setBounds(184, 196, 86, 20);
		add(editorPaneColorVerde);
		
		JEditorPane editorPaneColorAzul = new JEditorPane();
		editorPaneColorAzul.setBackground(new Color(135, 206, 250));
		editorPaneColorAzul.setBounds(318, 196, 86, 20);
		add(editorPaneColorAzul);
		
		JButton btnNewButtonModificarCarpeta = new JButton("Modificar Carpeta");
		btnNewButtonModificarCarpeta.setBounds(56, 91, 203, 23);
		add(btnNewButtonModificarCarpeta);
		
		
	}
}
