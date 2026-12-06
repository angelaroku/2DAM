package ies.piobaroja.dam2.accesoadatos.studyapp.vista;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import ies.piobaroja.dam2.accesoadatos.studyapp.controlador.ColeccionCrearControlador;
import ies.piobaroja.dam2.accesoadatos.studyapp.controlador.ColeccionEliminarControlador;

public class ColeccionEliminarVista extends JPanel{
	private static final long serialVersionUID = 1L;

	private JButton btnNewButtonEliminarFicha;
	private ColeccionEliminarControlador controlador;
	
	private JTextField textFieldColeccionTemaContenido;

	public ColeccionEliminarVista() {
		setLayout(null);

		JLabel lblNewLabelEliminarColeccion = new JLabel("Eliminar Coleccion");
		lblNewLabelEliminarColeccion.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabelEliminarColeccion.setBounds(72, 32, 276, 14);
		add(lblNewLabelEliminarColeccion);
		
		JLabel lblNewLabelColeccionTema = new JLabel("Tema: ");
		lblNewLabelColeccionTema.setBounds(72, 97, 105, 14);
		add(lblNewLabelColeccionTema);

		textFieldColeccionTemaContenido = new JTextField();
		textFieldColeccionTemaContenido.setBounds(172, 94, 160, 20);
		add(textFieldColeccionTemaContenido);
		textFieldColeccionTemaContenido.setColumns(10);
		
		
		btnNewButtonEliminarFicha = new JButton("Eliminar");
		btnNewButtonEliminarFicha.setBounds(172, 196, 105, 27);
		add(btnNewButtonEliminarFicha);
		//conexion de boton con controlador
		btnNewButtonEliminarFicha.addActionListener(controlador);
	}
	
	//Metodos que recogen datos relacionados con más clases que la vista

}
