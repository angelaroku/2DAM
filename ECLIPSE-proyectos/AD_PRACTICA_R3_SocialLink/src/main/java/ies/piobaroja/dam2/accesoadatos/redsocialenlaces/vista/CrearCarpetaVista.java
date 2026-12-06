package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador.CrearCarpetaControlador;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.TipoColor;

import javax.swing.JRadioButton;
import javax.swing.JEditorPane;
import java.awt.Color;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import java.awt.Font;

public class CrearCarpetaVista  extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField textFieldNombreCarpeta;
	private CrearCarpetaControlador controlador;
	
	private JRadioButton rdbtnNewRadioButtonRojo;
	private JRadioButton rdbtnNewRadioButtonVerde;
	private JRadioButton rdbtnNewRadioButtonAzul;
	
	public CrearCarpetaVista() {
		setLayout(null);
		controlador=new CrearCarpetaControlador(this);

		
		JLabel lblNewLabelIndicaciones1 = new JLabel("Aqui podrás crear carpetas nuevas");
		lblNewLabelIndicaciones1.setBounds(139, 32, 253, 14);
		add(lblNewLabelIndicaciones1);
		
		JLabel lblNewLabelNombreCarpeta = new JLabel("Nombre Carpeta:");
		lblNewLabelNombreCarpeta.setBounds(62, 57, 131, 14);
		add(lblNewLabelNombreCarpeta);
		
		textFieldNombreCarpeta = new JTextField();
		textFieldNombreCarpeta.setBounds(183, 54, 239, 20);
		add(textFieldNombreCarpeta);
		textFieldNombreCarpeta.setColumns(10);
		

		JButton btnNewButtonCrearCarpeta = new JButton("Crear Carpeta");
		btnNewButtonCrearCarpeta.setBounds(62, 82, 155, 23);
		add(btnNewButtonCrearCarpeta);
		btnNewButtonCrearCarpeta.addActionListener(controlador);
		
		rdbtnNewRadioButtonRojo = new JRadioButton("Rojo");
		rdbtnNewRadioButtonRojo.setBounds(62, 161, 98, 23);
		add(rdbtnNewRadioButtonRojo);
		
		rdbtnNewRadioButtonVerde = new JRadioButton("Verde");
		rdbtnNewRadioButtonVerde.setBounds(183, 161, 105, 23);
		add(rdbtnNewRadioButtonVerde);
		
		rdbtnNewRadioButtonAzul = new JRadioButton("Azul");
		rdbtnNewRadioButtonAzul.setBounds(302, 161, 98, 23);
		add(rdbtnNewRadioButtonAzul);

		//ELEMENTO ButtonGroup, Me agrupa los buttons de colores asi --> SOLO UNO VALE
		ButtonGroup tipoColorCarpetaButtonGroup = new ButtonGroup();
		tipoColorCarpetaButtonGroup.add(rdbtnNewRadioButtonRojo);
		tipoColorCarpetaButtonGroup.add(rdbtnNewRadioButtonAzul);
		tipoColorCarpetaButtonGroup.add(rdbtnNewRadioButtonVerde);

		
		JLabel lblNewLabelElegirColor = new JLabel("Opciones avanzadas (Elige un color para tu carpeta:)");
		lblNewLabelElegirColor.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 11));
		lblNewLabelElegirColor.setBounds(62, 140, 326, 14);
		add(lblNewLabelElegirColor);
		
		JEditorPane editorPaneColorRojo = new JEditorPane();
		editorPaneColorRojo.setBackground(new Color(220, 20, 60));
		editorPaneColorRojo.setBounds(62, 192, 86, 13);
		add(editorPaneColorRojo);
		
		JEditorPane editorPaneColorVerde = new JEditorPane();
		editorPaneColorVerde.setBackground(new Color(154, 205, 50));
		editorPaneColorVerde.setBounds(183, 191, 86, 14);
		add(editorPaneColorVerde);
		
		JEditorPane editorPaneColorAzul = new JEditorPane();
		editorPaneColorAzul.setBackground(new Color(135, 206, 250));
		editorPaneColorAzul.setBounds(302, 191, 86, 14);
		add(editorPaneColorAzul);
		
	}
	
	//metodos GETERS por cada elemento que recojo
	public String getNombreVistaCarpeta() {
		return textFieldNombreCarpeta.getText();
	}


	public TipoColor getColorSeleccionado() {
		TipoColor colorROJO = TipoColor.ROJO;
		TipoColor  colorVERDE = TipoColor.VERDE;
		TipoColor  colorAZUL = TipoColor.AZUL;
		
		if (rdbtnNewRadioButtonRojo.isSelected())
			return colorROJO;
		if (rdbtnNewRadioButtonVerde.isSelected())
			return colorVERDE;
		if (rdbtnNewRadioButtonAzul.isSelected())
			return colorAZUL;
		
		return null;
	}

//TRATAMIENTO DE ERRORES Y EXITO
	public void OK() {
		JOptionPane.showMessageDialog(
				JOptionPane.getFrameForComponent(textFieldNombreCarpeta), "La Carpeta se ha agregado correctamente");		
	}
	
	public void ERROR(String mensaje) {
		JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
	}
	
}
