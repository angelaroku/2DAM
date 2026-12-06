package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador.ExportarDatosControlador;

import javax.swing.JButton;
import javax.swing.JRadioButton;
import java.awt.Font;

public class ExportarDatosVista extends JPanel {
	private static final long serialVersionUID = 1L;
	private ExportarDatosControlador controlador;
	private JTextField textFieldNombreElemento;
	private JRadioButton  	rdbtnRadioButtonXml, rdbtnRadioButtonJson , rdbtnRadioButtonObj, rdbtnRadioButtonCsv;
	
	public ExportarDatosVista() {
		setLayout(null);
		controlador=new ExportarDatosControlador(this);
		

		JLabel lblNewLabel_1 = new JLabel("EXPORTACIÓN DE DATOS");
		lblNewLabel_1.setFont(new Font("Verdana", Font.PLAIN, 14));
		lblNewLabel_1.setBounds(179, 59, 260, 14);
		add(lblNewLabel_1);
		
		JLabel lblNewLabelIndicacion_1 = new JLabel("Aqui podrás exportar los datos de tu biblioteca que desees.");
		lblNewLabelIndicacion_1.setBounds(135, 84, 372, 14);
		add(lblNewLabelIndicacion_1);
		

		JLabel lblNewLabelIndicacion_2 = new JLabel("Podrás exportar los datos de tus \"Mapas\", \"Bloques\" o \"Carpetas\".");
		lblNewLabelIndicacion_2.setBounds(77, 134, 379, 14);
		add(lblNewLabelIndicacion_2);
		
		JLabel lblNewLabelIndicacion_3 = new JLabel(" Elige cual de estas tres quieres exportar y el tipo de fichero que desees.");
		lblNewLabelIndicacion_3.setBounds(79, 150, 372, 14);
		add(lblNewLabelIndicacion_3);

		JLabel lblNewLabelNombreElementoExportar = new JLabel("Nombre elemento: ");
		lblNewLabelNombreElementoExportar.setBounds(79, 202, 99, 14);
		add(lblNewLabelNombreElementoExportar);
		
		textFieldNombreElemento = new JTextField();
		textFieldNombreElemento.setBounds(188, 199, 242, 20);
		add(textFieldNombreElemento);
		textFieldNombreElemento.setColumns(10);
		
		
		JLabel lblNewLabelIndicacion_4 = new JLabel("Podrás exportar en ficheros:  XML , JSON, OBJ. CSV");
		lblNewLabelIndicacion_4.setBounds(77, 238, 387, 14);
		add(lblNewLabelIndicacion_4);
		
		
		rdbtnRadioButtonXml = new JRadioButton(".xml");
		rdbtnRadioButtonXml.setFont(new Font("Tahoma", Font.BOLD, 13));
		rdbtnRadioButtonXml.setBounds(54, 295, 109, 23);
		add(rdbtnRadioButtonXml);
		
		rdbtnRadioButtonJson = new JRadioButton(".json");
		rdbtnRadioButtonJson.setFont(new Font("Tahoma", Font.BOLD, 13));
		rdbtnRadioButtonJson.setBounds(179, 295, 109, 23);
		add(rdbtnRadioButtonJson);
		
		rdbtnRadioButtonObj = new JRadioButton(".obj");
		rdbtnRadioButtonObj.setFont(new Font("Tahoma", Font.BOLD, 13));
		rdbtnRadioButtonObj.setBounds(317, 295, 109, 23);
		add(rdbtnRadioButtonObj);
		
		rdbtnRadioButtonCsv = new JRadioButton(".csv");
		rdbtnRadioButtonCsv.setFont(new Font("Tahoma", Font.BOLD, 13));
		rdbtnRadioButtonCsv.setBounds(451, 295, 109, 23);
		add(rdbtnRadioButtonCsv);
		
		

		JButton btnNewButtonExportarDatos = new JButton("Exportar");
		btnNewButtonExportarDatos.setBounds(217, 364, 119, 23);
		add(btnNewButtonExportarDatos);
		btnNewButtonExportarDatos.addActionListener(controlador);
	}


	public boolean isXMLSelected() {
		return rdbtnRadioButtonXml.isSelected();
	}
	
	public boolean isJSONSelected() {
		return rdbtnRadioButtonJson.isSelected();
	}
	
	public boolean isCSVSelected() {
		return rdbtnRadioButtonObj.isSelected();
	}
	
	public boolean isObjSelected() {
		return rdbtnRadioButtonCsv.isSelected();
	}
	

	public String getNombFichero() {
		return textFieldNombreElemento.getText();
	}
	
	public void OK(String mensaje) {
		JOptionPane.showMessageDialog(
				JOptionPane.getFrameForComponent(textFieldNombreElemento), 
				mensaje);		

	}
	
	public void error(String mensaje) {
		JOptionPane.showMessageDialog(
				JOptionPane.getFrameForComponent(textFieldNombreElemento), mensaje);		
	}
}
