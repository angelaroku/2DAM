package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista;

import java.awt.Color;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JEditorPane;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador.ConsultarCarpetaControlador;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador.ModificarCarpetaControlador;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.Carpeta;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.TipoColor;

import java.awt.Font;

public class ModificarCarpetaVista extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField textFieldEditNombreCarpeta;

	private JTextField textFieldNuevoNombreCarpeta;

	private JRadioButton rdbtnNewRadioButtonEditRojo;
	private JRadioButton rdbtnNewRadioButtonEditVerde;
	private JRadioButton rdbtnNewRadioButtonEditAzul;

	private ConsultarCarpetaControlador controladorConsulta;
	private ModificarCarpetaControlador controlador;
	
	private JButton btnNewButtonCargarCarpeta;
	private JButton btnNewButtonModificarCarpeta;
	
	
	public ModificarCarpetaVista() {
		setLayout(null);
		controlador= new ModificarCarpetaControlador(this);
		controladorConsulta = new ConsultarCarpetaControlador(this);
		
		JLabel lblNewLabelIndicaciones1 = new JLabel("Aqui podrás modificar carpetas que ya hayas creado");
		lblNewLabelIndicaciones1.setFont(new Font("Tahoma", Font.ITALIC, 11));
		lblNewLabelIndicaciones1.setBounds(138, 38, 360, 14);
		add(lblNewLabelIndicaciones1);

		JLabel lblPrimeroEncontremosTu = new JLabel("Primero encontremos tu carpeta");
		lblPrimeroEncontremosTu.setBounds(56, 62, 404, 14);
		add(lblPrimeroEncontremosTu);

		JLabel lblNewLabelEditNombreCarpeta = new JLabel("Nombre Carpeta:");
		lblNewLabelEditNombreCarpeta.setBounds(56, 94, 83, 14);
		add(lblNewLabelEditNombreCarpeta);

		textFieldEditNombreCarpeta = new JTextField();
		textFieldEditNombreCarpeta.setBounds(163, 91, 169, 20);
		add(textFieldEditNombreCarpeta);
		textFieldEditNombreCarpeta.setColumns(10);

		btnNewButtonCargarCarpeta = new JButton("CargarCarpeta");
		btnNewButtonCargarCarpeta.setBounds(351, 90, 89, 23);
		add(btnNewButtonCargarCarpeta);
		btnNewButtonCargarCarpeta.addActionListener(controladorConsulta);

		JLabel lblNewLabelNuevoNombreCarpeta = new JLabel("Nuevo Nombre Carpeta: ");
		lblNewLabelNuevoNombreCarpeta.setBounds(56, 220, 146, 14);
		add(lblNewLabelNuevoNombreCarpeta);

		textFieldNuevoNombreCarpeta = new JTextField();
		textFieldNuevoNombreCarpeta.setBounds(199, 217, 261, 20);
		add(textFieldNuevoNombreCarpeta);
		textFieldNuevoNombreCarpeta.setColumns(10);

		JLabel lblNewLabelElegirColor = new JLabel(
				"Opcional (Elige un color para tu carpeta o dejalo como predeterminado) :");
		lblNewLabelElegirColor.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 11));
		lblNewLabelElegirColor.setBounds(56, 258, 438, 14);
		add(lblNewLabelElegirColor);

		rdbtnNewRadioButtonEditRojo = new JRadioButton("Rojo");
		rdbtnNewRadioButtonEditRojo.setBounds(116, 291, 86, 23);
		add(rdbtnNewRadioButtonEditRojo);

		rdbtnNewRadioButtonEditVerde = new JRadioButton("Verde");
		rdbtnNewRadioButtonEditVerde.setBounds(258, 291, 83, 23);
		add(rdbtnNewRadioButtonEditVerde);

		rdbtnNewRadioButtonEditAzul = new JRadioButton("Azul");
		rdbtnNewRadioButtonEditAzul.setBounds(395, 291, 86, 23);
		add(rdbtnNewRadioButtonEditAzul);

		// ELEMENTO ButtonGroup, Me agrupa los buttons como en "crear"--> SOLO UNO VALE
		ButtonGroup tipoColorCarpetaButtonGroup = new ButtonGroup();
		tipoColorCarpetaButtonGroup.add(rdbtnNewRadioButtonEditRojo);
		tipoColorCarpetaButtonGroup.add(rdbtnNewRadioButtonEditAzul);
		tipoColorCarpetaButtonGroup.add(rdbtnNewRadioButtonEditVerde);

		JEditorPane editorPaneColorRojo = new JEditorPane();
		editorPaneColorRojo.setBackground(new Color(220, 20, 60));
		editorPaneColorRojo.setBounds(116, 334, 86, 20);
		add(editorPaneColorRojo);

		JEditorPane editorPaneColorVerde = new JEditorPane();
		editorPaneColorVerde.setBackground(new Color(154, 205, 50));
		editorPaneColorVerde.setBounds(258, 334, 86, 20);
		add(editorPaneColorVerde);

		JEditorPane editorPaneColorAzul = new JEditorPane();
		editorPaneColorAzul.setBackground(new Color(135, 206, 250));
		editorPaneColorAzul.setBounds(395, 334, 86, 20);
		add(editorPaneColorAzul);

		btnNewButtonModificarCarpeta = new JButton("Modificar Carpeta");
		btnNewButtonModificarCarpeta.setBounds(206, 397, 203, 23);
		add(btnNewButtonModificarCarpeta);
		btnNewButtonModificarCarpeta.addActionListener(controlador);
		
	}



//metodos GETERS por cada elemento que recojo

	public String getNombreOriginalCarpeta() {
		return textFieldEditNombreCarpeta.getText();
	}

	public String getNombreModificadoCarpeta() {
		return textFieldNuevoNombreCarpeta.getText();
	}

	public TipoColor getColorModificadoSeleccionado() {
		TipoColor colorROJO = TipoColor.ROJO;
		TipoColor colorVERDE = TipoColor.VERDE;
		TipoColor colorAZUL = TipoColor.AZUL;

		if (rdbtnNewRadioButtonEditRojo.isSelected())
			return colorROJO;
		if (rdbtnNewRadioButtonEditVerde.isSelected())
			return colorVERDE;
		if (rdbtnNewRadioButtonEditAzul.isSelected())
			return colorAZUL;

		return null;
	}
	
	//METODOS SET para poner los datos originales en la visual de la carpeta 
	
	
	public void setDatosOriginalesCarpetaVista (Carpeta carpeta) {
		String nombreOriginal = carpeta.getNombreCarpeta();
		textFieldNuevoNombreCarpeta.setText(nombreOriginal);

		TipoColor colorORIGINAL= carpeta.getColorCarpeta();
		if (colorORIGINAL != null) {
			switch (colorORIGINAL) {
				case ROJO:
					rdbtnNewRadioButtonEditRojo.setSelected(true);
					break;
				case VERDE:
					rdbtnNewRadioButtonEditVerde.setSelected(true);
					break;
				case AZUL:
					rdbtnNewRadioButtonEditAzul.setSelected(true);
					break;
				
			}
		}
		
		
		
	}
	

	//TRATAMIENTO DE ERRORES Y EXITO
		public void OK() {
			JOptionPane.showMessageDialog(
					JOptionPane.getFrameForComponent(textFieldNuevoNombreCarpeta), "Carpeta modificada correctamente");		
		}
		
		public void ERROR(String mensaje) {
			JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
		}

}
