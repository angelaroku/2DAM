package ies.piobaroja.dam2.accesoadatos.studyapp.vista;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import ies.piobaroja.dam2.accesoadatos.studyapp.controlador.ColeccionModificarControlador;

public class ColeccionModificarVista extends JPanel{
	private static final long serialVersionUID = 1L;

	private JButton btnNewButtonModificarFicha;
	private JButton  btnNewButtonColeccionAgregarFichas;
	private ColeccionModificarControlador controlador;

	private JTextField textFieldColeccionTemaContenido;
	private JTextField textFieldColeccionNombreFichaContenido;
	private JButton btnNewButtonEliminar;

	public ColeccionModificarVista() {
		setLayout(null);
		JLabel lblNewLabelModificarColeccion = new JLabel("Modificar Coleccion");
		lblNewLabelModificarColeccion.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabelModificarColeccion.setBounds(72, 32, 276, 14);
		add(lblNewLabelModificarColeccion);
		
		JLabel lblNewLabelColeccionTema = new JLabel("Tema: ");
		lblNewLabelColeccionTema.setBounds(72, 97, 105, 14);
		add(lblNewLabelColeccionTema);
		
		textFieldColeccionTemaContenido = new JTextField();
		textFieldColeccionTemaContenido.setBounds(172, 94, 160, 20);
		add(textFieldColeccionTemaContenido);
		textFieldColeccionTemaContenido.setColumns(10);
		
		JLabel lblNewLabelColeccionNombreFichas = new JLabel("Nombre Ficha: ");
		lblNewLabelColeccionNombreFichas.setBounds(72, 140, 105, 14);
		add(lblNewLabelColeccionNombreFichas);
		
		textFieldColeccionNombreFichaContenido = new JTextField();
		textFieldColeccionNombreFichaContenido.setBounds(172, 137, 160, 20);
		add(textFieldColeccionNombreFichaContenido);
		textFieldColeccionNombreFichaContenido.setColumns(10);
		
		btnNewButtonColeccionAgregarFichas = new JButton("Agregar");
		btnNewButtonColeccionAgregarFichas.setBounds(353, 138, 85, 19);
		add(btnNewButtonColeccionAgregarFichas);
		
		btnNewButtonEliminar = new JButton("Eliminar");
		btnNewButtonEliminar.setBounds(353, 168, 85, 20);
		add(btnNewButtonEliminar);

		btnNewButtonModificarFicha = new JButton("Modificar");
		btnNewButtonModificarFicha.setBounds(172, 196, 105, 27);
		add(btnNewButtonModificarFicha);
		//conexion de boton con controlador
		btnNewButtonModificarFicha.addActionListener(controlador);
	}
	
	//Metodos que recogen datos relacionados con más clases que la vista

}

