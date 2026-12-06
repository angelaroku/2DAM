package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador.ConsultarBloqueControlador;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador.ModificarBloqueControlador;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.Bloque;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.Carpeta;

import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JEditorPane;
import java.awt.Font;
import java.util.ArrayList;

public class ModificarBloqueVista extends JPanel{
	

	private static final long serialVersionUID = 1L;
	private JTextField textFieldNombreBloque;
	private JTextField textFieldNuevoNombreBloque;
	
	private JTextField textFieldEnlaceEdit1;
	private JTextField textFieldEnlaceEdit2;
	private JTextField textFieldEnlaceEdit3;
	private JTextField textFieldEnlaceEdit4;
	private JTextField textFieldEnlaceEdit5;
	private JTextField textFieldEnlaceEdit6;
	private JTextField textFieldEnlaceEdit7;
	private JTextField textFieldEnlaceEdit8;
	private JTextField textFieldEnlaceEdit9;
	private JTextField textFieldEnlaceEdit10;
	
	private ConsultarBloqueControlador controladorConsulta;
	private ModificarBloqueControlador controlador;

	private JButton btnNewButtonCargarBloque;
	private JButton btnNewButtonModificarBloque;
	
	
	public ModificarBloqueVista() {
		setLayout(null);
		controlador= new ModificarBloqueControlador(this);
		controladorConsulta = new ConsultarBloqueControlador(this);
		
		JLabel lblNewLabelIndicacion1 = new JLabel("Aquí podrás editar tus bloques");
		lblNewLabelIndicacion1.setFont(new Font("Tahoma", Font.ITALIC, 11));
		lblNewLabelIndicacion1.setBounds(281, 35, 196, 14);
		add(lblNewLabelIndicacion1);
		

		JLabel lblNewLabelIndicaciones2 = new JLabel("Primero encontremos tu bloque");
		lblNewLabelIndicaciones2.setBounds(37, 60, 404, 14);
		add(lblNewLabelIndicaciones2);
		
		JLabel lblNewLabelNombreBloque = new JLabel("Nombre Bloque:");
		lblNewLabelNombreBloque.setBounds(37, 83, 196, 14);
		add(lblNewLabelNombreBloque);
		
		textFieldNombreBloque = new JTextField();
		textFieldNombreBloque.setBounds(136, 80, 181, 20);
		add(textFieldNombreBloque);
		textFieldNombreBloque.setColumns(10);
		

		btnNewButtonCargarBloque = new JButton("Cargar Bloque");
		btnNewButtonCargarBloque.setBounds(345, 79, 163, 23);
		add(btnNewButtonCargarBloque);
		btnNewButtonCargarBloque.addActionListener(controladorConsulta);
		
		

		JLabel lblNewLabelNuevoNombreBloque = new JLabel("Nuevo Nombre Bloque:");
		lblNewLabelNuevoNombreBloque.setBounds(37, 177, 142, 14);
		add(lblNewLabelNuevoNombreBloque);

		textFieldNuevoNombreBloque = new JTextField();
		textFieldNuevoNombreBloque.setBounds(184, 174, 227, 20);
		add(textFieldNuevoNombreBloque);
		textFieldNuevoNombreBloque.setColumns(10);
		
		
		JLabel lblNewLabelEditarEnlaces = new JLabel("Editar Enlaces: ");
		lblNewLabelEditarEnlaces.setBounds(40, 202, 126, 14);
		add(lblNewLabelEditarEnlaces);
		

		textFieldEnlaceEdit1 = new JTextField();
		textFieldEnlaceEdit1.setBackground(new Color(176, 224, 230));
		textFieldEnlaceEdit1.setBounds(64, 260, 102, 20);
		add(textFieldEnlaceEdit1);
		textFieldEnlaceEdit1.setColumns(10);
		
		textFieldEnlaceEdit2 = new JTextField();
		textFieldEnlaceEdit2.setBackground(new Color(176, 224, 230));
		textFieldEnlaceEdit2.setBounds(184, 260, 96, 20);
		add(textFieldEnlaceEdit2);
		textFieldEnlaceEdit2.setColumns(10);
		
		textFieldEnlaceEdit3 = new JTextField();
		textFieldEnlaceEdit3.setBackground(new Color(176, 224, 230));
		textFieldEnlaceEdit3.setBounds(290, 260, 96, 20);
		add(textFieldEnlaceEdit3);
		textFieldEnlaceEdit3.setColumns(10);
		
		textFieldEnlaceEdit4 = new JTextField();
		textFieldEnlaceEdit4.setBackground(new Color(176, 224, 230));
		textFieldEnlaceEdit4.setBounds(406, 260, 102, 20);
		add(textFieldEnlaceEdit4);
		textFieldEnlaceEdit4.setColumns(10);
		
		textFieldEnlaceEdit5 = new JTextField();
		textFieldEnlaceEdit5.setBackground(new Color(176, 224, 230));
		textFieldEnlaceEdit5.setBounds(63, 302, 103, 20);
		add(textFieldEnlaceEdit5);
		textFieldEnlaceEdit5.setColumns(10);
		
		textFieldEnlaceEdit6 = new JTextField();
		textFieldEnlaceEdit6.setBackground(new Color(176, 224, 230));
		textFieldEnlaceEdit6.setBounds(184, 302, 96, 20);
		add(textFieldEnlaceEdit6);
		textFieldEnlaceEdit6.setColumns(10);
		
		textFieldEnlaceEdit7 = new JTextField();
		textFieldEnlaceEdit7.setBackground(new Color(176, 224, 230));
		textFieldEnlaceEdit7.setBounds(290, 302, 96, 20);
		add(textFieldEnlaceEdit7);
		textFieldEnlaceEdit7.setColumns(10);
		
		textFieldEnlaceEdit8 = new JTextField();
		textFieldEnlaceEdit8.setBackground(new Color(176, 224, 230));
		textFieldEnlaceEdit8.setBounds(406, 302, 102, 20);
		add(textFieldEnlaceEdit8);
		textFieldEnlaceEdit8.setColumns(10);
		
		textFieldEnlaceEdit9 = new JTextField();
		textFieldEnlaceEdit9.setBackground(new Color(176, 224, 230));
		textFieldEnlaceEdit9.setBounds(184, 343, 96, 20);
		add(textFieldEnlaceEdit9);
		textFieldEnlaceEdit9.setColumns(10);
		
		textFieldEnlaceEdit10 = new JTextField();
		textFieldEnlaceEdit10.setBackground(new Color(176, 224, 230));
		textFieldEnlaceEdit10.setBounds(290, 343, 96, 20);
		add(textFieldEnlaceEdit10);
		textFieldEnlaceEdit10.setColumns(10);
		
		
		JEditorPane editorPane = new JEditorPane();
		editorPane.setBackground(new Color(70, 130, 180));
		editorPane.setBounds(37, 228, 496, 150);
		add(editorPane);
		
		btnNewButtonModificarBloque = new JButton("Modificar Bloque");
		btnNewButtonModificarBloque.setBounds(184, 389, 212, 23);
		add(btnNewButtonModificarBloque);
		btnNewButtonModificarBloque.addActionListener(controlador);
	}


	//metodos GETERS por cada elemento que recojo
	public String getNombreOriginalBloque() {
		return textFieldNombreBloque.getText();
	}

	public String getNombreModificadoBloque() {
		return textFieldNuevoNombreBloque.getText();
	}

	public ArrayList<String> getEnlacesModificados() {
        ArrayList<String> enlaces = new ArrayList<>();
        enlaces.add(textFieldEnlaceEdit1.getText());
        enlaces.add(textFieldEnlaceEdit2.getText());
        enlaces.add(textFieldEnlaceEdit3.getText());
        enlaces.add(textFieldEnlaceEdit4.getText());
        enlaces.add(textFieldEnlaceEdit5.getText());
        enlaces.add(textFieldEnlaceEdit6.getText());
        enlaces.add(textFieldEnlaceEdit7.getText());
        enlaces.add(textFieldEnlaceEdit8.getText());
        enlaces.add(textFieldEnlaceEdit9.getText());
        enlaces.add(textFieldEnlaceEdit10.getText());
        return enlaces;
    }
	

	//METODOS SET para poner los datos originales en la visual de la carpeta 
	
	 public void setDatosOriginalesBloquesVista(Bloque bloque) {
	        textFieldNuevoNombreBloque.setText(bloque.getNombreBloque());
	        ArrayList<String> enlaces = bloque.getEnlaces();
	        if(enlaces.size() > 0) textFieldEnlaceEdit1.setText(enlaces.get(0));
	        if(enlaces.size() > 1) textFieldEnlaceEdit2.setText(enlaces.get(1));
	        if(enlaces.size() > 2) textFieldEnlaceEdit3.setText(enlaces.get(2));
	        if(enlaces.size() > 3) textFieldEnlaceEdit4.setText(enlaces.get(3));
	        if(enlaces.size() > 4) textFieldEnlaceEdit5.setText(enlaces.get(4));
	        if(enlaces.size() > 5) textFieldEnlaceEdit6.setText(enlaces.get(5));
	        if(enlaces.size() > 6) textFieldEnlaceEdit7.setText(enlaces.get(6));
	        if(enlaces.size() > 7) textFieldEnlaceEdit8.setText(enlaces.get(7));
	        if(enlaces.size() > 8) textFieldEnlaceEdit9.setText(enlaces.get(8));
	        if(enlaces.size() > 9) textFieldEnlaceEdit10.setText(enlaces.get(9));
	    }


	//TRATAMIENTO DE ERRORES Y EXITO
		public void OK() {
			JOptionPane.showMessageDialog(
					JOptionPane.getFrameForComponent(textFieldNuevoNombreBloque), "Bloque modificado correctamente");		
		}
		
		public void ERROR(String mensaje) {
			JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
		}

}
