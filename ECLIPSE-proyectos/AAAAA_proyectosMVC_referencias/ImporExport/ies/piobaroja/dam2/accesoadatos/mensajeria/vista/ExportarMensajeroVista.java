package ies.piobaroja.dam2.accesoadatos.mensajeria.vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import ies.piobaroja.dam2.accesoadatos.mensajeria.controlador.ExportarMensajeroControlador;

import javax.swing.JRadioButton;
import javax.swing.JButton;

public class ExportarMensajeroVista extends JPanel{
	private JTextField textFieldNombreFichero;
	private ExportarMensajeroControlador controlador;
	private JRadioButton rdbtnXml, rdbtnJson,rdbtnCsv, rdbtnObj;
	
	public ExportarMensajeroVista() {
		setLayout(null);
		controlador=new ExportarMensajeroControlador(this);
		
		JLabel lblExportarFicherosMensajero = new JLabel("Exportar ficheros mensajero");
		lblExportarFicherosMensajero.setBounds(118, 24, 194, 17);
		add(lblExportarFicherosMensajero);
		
		JLabel lblNombreFichero = new JLabel("Nombre fichero:");
		lblNombreFichero.setBounds(64, 60, 114, 17);
		add(lblNombreFichero);
		
		textFieldNombreFichero = new JTextField();
		textFieldNombreFichero.setBounds(178, 58, 114, 21);
		add(textFieldNombreFichero);
		textFieldNombreFichero.setColumns(10);
		
		rdbtnXml = new JRadioButton("xml");
		rdbtnXml.setBounds(37, 97, 66, 25);
		add(rdbtnXml);
		
		rdbtnJson = new JRadioButton("json");
		rdbtnJson.setBounds(107, 97, 71, 25);
		add(rdbtnJson);
		
		rdbtnCsv = new JRadioButton("csv");
		rdbtnCsv.setBounds(178, 97, 55, 25);
		add(rdbtnCsv);
		
		rdbtnObj = new JRadioButton("obj");
		rdbtnObj.setBounds(230, 97, 62, 25);
		add(rdbtnObj);
		
		JButton btnExportar = new JButton("Exportar");
		btnExportar.setBounds(139, 140, 105, 27);
		add(btnExportar);
		btnExportar.addActionListener(controlador);
	}
	
	public boolean isXMLSelected() {
		return rdbtnXml.isSelected();
	}
	
	public boolean isJSONSelected() {
		return rdbtnJson.isSelected();
	}
	
	public boolean isCSVSelected() {
		return rdbtnCsv.isSelected();
	}
	
	public boolean isObjSelected() {
		return rdbtnObj.isSelected();
	}
	
	public String getNombFichero() {
		return textFieldNombreFichero.getText();
	}
	
	public void OK(String mensaje) {
		JOptionPane.showMessageDialog(
				JOptionPane.getFrameForComponent(textFieldNombreFichero), 
				mensaje);		

	}
	
	public void error(String mensaje) {
		JOptionPane.showMessageDialog(
				JOptionPane.getFrameForComponent(textFieldNombreFichero), mensaje);		
	}
}
