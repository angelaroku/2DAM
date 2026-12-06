package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class ImportarDatosVista extends JPanel  {

	private static final long serialVersionUID = 1L;
	private JTextField textField;

	
	
	public ImportarDatosVista() {
	setLayout(null);
		

		JLabel lblNewLabel_1 = new JLabel("IMPORTACIÓN DE DATOS");
		lblNewLabel_1.setFont(new Font("Verdana", Font.PLAIN, 14));
		lblNewLabel_1.setBounds(179, 59, 276, 14);
		add(lblNewLabel_1);
		
		JLabel lblNewLabelIndicacion_1 = new JLabel("Aqui podrás importar los datos de tu biblioteca que desees.");
		lblNewLabelIndicacion_1.setBounds(135, 84, 372, 14);
		add(lblNewLabelIndicacion_1);
		

		JLabel lblNewLabelIndicacion_2 = new JLabel("Podrás importar los datos de tus \"Mapas\", \"Bloques\" o \"Carpetas\".");
		lblNewLabelIndicacion_2.setBounds(77, 134, 379, 14);
		add(lblNewLabelIndicacion_2);
		
		JLabel lblNewLabelIndicacion_3 = new JLabel(" Elige cual de estas tres quieres importar y el tipo de fichero que es.");
		lblNewLabelIndicacion_3.setBounds(79, 150, 372, 14);
		add(lblNewLabelIndicacion_3);

		JLabel lblNewLabelNombreElementoImportar = new JLabel("Nombre elemento: ");
		lblNewLabelNombreElementoImportar.setBounds(79, 202, 99, 14);
		add(lblNewLabelNombreElementoImportar);
		
		textField = new JTextField();
		textField.setBounds(188, 199, 242, 20);
		add(textField);
		textField.setColumns(10);
		
		
		JLabel lblNewLabelIndicacion_4 = new JLabel("Podrás importar ficheros:  XML , JSON, OBJ. CSV");
		lblNewLabelIndicacion_4.setBounds(77, 238, 387, 14);
		add(lblNewLabelIndicacion_4);
		
		
		JRadioButton rdbtnNewRadioButtonXml_Importar = new JRadioButton(".xml");
		rdbtnNewRadioButtonXml_Importar.setFont(new Font("Tahoma", Font.BOLD, 13));
		rdbtnNewRadioButtonXml_Importar.setBounds(54, 295, 109, 23);
		add(rdbtnNewRadioButtonXml_Importar);
		
		JRadioButton rdbtnNewRadioButtonJson_Importar = new JRadioButton(".json");
		rdbtnNewRadioButtonJson_Importar.setFont(new Font("Tahoma", Font.BOLD, 13));
		rdbtnNewRadioButtonJson_Importar.setBounds(179, 295, 109, 23);
		add(rdbtnNewRadioButtonJson_Importar);
		
		JRadioButton rdbtnNewRadioButtonObj_Importar = new JRadioButton(".obj");
		rdbtnNewRadioButtonObj_Importar.setFont(new Font("Tahoma", Font.BOLD, 13));
		rdbtnNewRadioButtonObj_Importar.setBounds(317, 295, 109, 23);
		add(rdbtnNewRadioButtonObj_Importar);
		
		JRadioButton rdbtnNewRadioButtonCsv_Importar = new JRadioButton(".csv");
		rdbtnNewRadioButtonCsv_Importar.setFont(new Font("Tahoma", Font.BOLD, 13));
		rdbtnNewRadioButtonCsv_Importar.setBounds(451, 295, 109, 23);
		add(rdbtnNewRadioButtonCsv_Importar);
		
		

		JButton btnNewButtonImportarDatos = new JButton("Importar");
		btnNewButtonImportarDatos.setBounds(217, 364, 119, 23);
		add(btnNewButtonImportarDatos);
		
		
	}

}
