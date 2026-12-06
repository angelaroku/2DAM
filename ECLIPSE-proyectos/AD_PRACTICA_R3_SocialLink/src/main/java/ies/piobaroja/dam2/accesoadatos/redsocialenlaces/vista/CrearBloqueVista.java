package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador.CrearBloqueControlador;

import javax.swing.JEditorPane;
import java.awt.Color;
import javax.swing.JButton;

public class CrearBloqueVista extends JPanel{
	

	private static final long serialVersionUID = 1L;	
	private JTextField textFieldNombreBloque;
	private JTextField textFieldEnlace1;
	private JTextField textFieldEnlace2;
	private JTextField textFieldEnlace3;
	private JTextField textFieldEnlace4;
	private JTextField textFieldEnlace5;
	private JTextField textFieldEnlace6;
	private JTextField textFieldEnlace7;
	private JTextField textFieldEnlace8;
	private JTextField textFieldEnlace9;
	private JTextField textFieldEnlace10;
	
	
	private JButton btnNewButton;
	private CrearBloqueControlador controlador;
	
	
	public CrearBloqueVista() {
		
		setLayout(null);
		controlador=new CrearBloqueControlador(this);
		
		JLabel lblNewLabelIndicacion1 = new JLabel("Aqui podrás crear un nuevo bloque de enlaces");
		lblNewLabelIndicacion1.setBounds(118, 32, 283, 22);
		add(lblNewLabelIndicacion1);
		
		JLabel lblNewLabelNombreBloque = new JLabel("Nombre del bloque:");
		lblNewLabelNombreBloque.setBounds(48, 75, 120, 14);
		add(lblNewLabelNombreBloque);
		
		textFieldNombreBloque = new JTextField();
		textFieldNombreBloque.setBounds(214, 72, 278, 20);
		add(textFieldNombreBloque);
		textFieldNombreBloque.setColumns(10);
		
		JLabel lblNewLabelIndicacion2 = new JLabel("Recuerda, por cada bloque, podrás agregar mínimo 1 enlace, máximo 10 enlaces.");
		lblNewLabelIndicacion2.setBounds(29, 102, 547, 14);
		add(lblNewLabelIndicacion2);

		textFieldEnlace1 = new JTextField();
		textFieldEnlace1.setBackground(new Color(176, 224, 230));
		textFieldEnlace1.setBounds(48, 144, 102, 20);
		add(textFieldEnlace1);
		textFieldEnlace1.setColumns(10);
		
		textFieldEnlace2 = new JTextField();
		textFieldEnlace2.setBackground(new Color(176, 224, 230));
		textFieldEnlace2.setBounds(163, 144, 96, 20);
		add(textFieldEnlace2);
		textFieldEnlace2.setColumns(10);
		
		textFieldEnlace3 = new JTextField();
		textFieldEnlace3.setBackground(new Color(176, 224, 230));
		textFieldEnlace3.setBounds(280, 144, 96, 20);
		add(textFieldEnlace3);
		textFieldEnlace3.setColumns(10);
		
		textFieldEnlace4 = new JTextField();
		textFieldEnlace4.setBackground(new Color(176, 224, 230));
		textFieldEnlace4.setBounds(390, 144, 102, 20);
		add(textFieldEnlace4);
		textFieldEnlace4.setColumns(10);
		
		textFieldEnlace5 = new JTextField();
		textFieldEnlace5.setBackground(new Color(176, 224, 230));
		textFieldEnlace5.setBounds(47, 186, 103, 20);
		add(textFieldEnlace5);
		textFieldEnlace5.setColumns(10);
		
		textFieldEnlace6 = new JTextField();
		textFieldEnlace6.setBackground(new Color(176, 224, 230));
		textFieldEnlace6.setBounds(163, 186, 96, 20);
		add(textFieldEnlace6);
		textFieldEnlace6.setColumns(10);
		
		textFieldEnlace7 = new JTextField();
		textFieldEnlace7.setBackground(new Color(176, 224, 230));
		textFieldEnlace7.setBounds(280, 186, 96, 20);
		add(textFieldEnlace7);
		textFieldEnlace7.setColumns(10);
		
		textFieldEnlace8 = new JTextField();
		textFieldEnlace8.setBackground(new Color(176, 224, 230));
		textFieldEnlace8.setBounds(390, 186, 102, 20);
		add(textFieldEnlace8);
		textFieldEnlace8.setColumns(10);
		
		textFieldEnlace9 = new JTextField();
		textFieldEnlace9.setBackground(new Color(176, 224, 230));
		textFieldEnlace9.setBounds(163, 229, 96, 20);
		add(textFieldEnlace9);
		textFieldEnlace9.setColumns(10);
		
		textFieldEnlace10 = new JTextField();
		textFieldEnlace10.setBackground(new Color(176, 224, 230));
		textFieldEnlace10.setBounds(280, 229, 96, 20);
		add(textFieldEnlace10);
		textFieldEnlace10.setColumns(10);
		
		
		JEditorPane editorPane = new JEditorPane();
		editorPane.setBackground(new Color(70, 130, 180));
		editorPane.setBounds(29, 128, 496, 150);
		add(editorPane);
		
		

		btnNewButton = new JButton("Crear Bloque");
		btnNewButton.setBounds(198, 289, 151, 23);
		add(btnNewButton);
		btnNewButton.addActionListener(controlador);
		
	}
	
	//metodos GETERS por cada elemento que recojo

	public String getNombreVistaBloque() {
		return textFieldNombreBloque.getText();
	}
	
	public String getVistaEnlace1() {
		return textFieldEnlace1.getText();
	}
	
	public String getVistaEnlace2() {
		return textFieldEnlace2.getText();
	}

	public String getVistaEnlace3() {
		return textFieldEnlace3.getText();
	}

	public String getVistaEnlace4() {
		return textFieldEnlace4.getText();
	}
	public String getVistaEnlace5() {
		return textFieldEnlace5.getText();
	}

	public String getVistaEnlace6() {
		return textFieldEnlace6.getText();
	}

	public String getVistaEnlace7() {
		return textFieldEnlace7.getText();
	}

	public String getVistaEnlace8() {
		return textFieldEnlace8.getText();
	}

	public String getVistaEnlace9() {
		return textFieldEnlace9.getText();
	}

	public String getVistaEnlace10() {
		return textFieldEnlace10.getText();
	}

	public void OK() {
		// TODO Auto-generated method stub
		JOptionPane.showMessageDialog(
				JOptionPane.getFrameForComponent(textFieldNombreBloque), "El Bloque se ha agregado correctamente");		
	}
	
	//METODO DE ERRORES
	public void ERROR(String mensaje) {
		JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
	}
	
}
