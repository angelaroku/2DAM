package ies.piobaroja.dam2.accesoadatos.studyapp.vista;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import ies.piobaroja.dam2.accesoadatos.studyapp.controlador.ColeccionCrearControlador;
import ies.piobaroja.dam2.accesoadatos.studyapp.controlador.FichaCrearControlador;
import javax.swing.SwingConstants;

public class ColeccionCrearVista extends JPanel{

	private JButton btnNewButtonCrearFicha;
	private JButton  btnNewButtonColeccionAgregarFichas;
	private ColeccionCrearControlador controlador;

	private JTextField textFieldColeccionTemaContenido;
	private JTextField textFieldColeccionNombreFichaContenido;
	
	private static final long serialVersionUID = 1L;
	public ColeccionCrearVista() {
		setLayout(null);


		JLabel lblNewLabelCrearColeccion = new JLabel("Crear Coleccion");
		lblNewLabelCrearColeccion.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabelCrearColeccion.setBounds(72, 32, 276, 14);
		add(lblNewLabelCrearColeccion);
		
		JLabel lblNewLabelColeccionTema = new JLabel("Tema: ");
		lblNewLabelColeccionTema.setBounds(72, 97, 105, 14);
		add(lblNewLabelColeccionTema);

		textFieldColeccionTemaContenido = new JTextField();
		textFieldColeccionTemaContenido.setBounds(172, 94, 160, 20);
		add(textFieldColeccionTemaContenido);
		textFieldColeccionTemaContenido.setColumns(10);
		
		JLabel lblNewLabelColeccionNombreFichas = new JLabel("Nombre Ficha: ");
		lblNewLabelColeccionNombreFichas.setBounds(72, 125, 105, 14);
		add(lblNewLabelColeccionNombreFichas);
		
		textFieldColeccionNombreFichaContenido = new JTextField();
		textFieldColeccionNombreFichaContenido.setBounds(172, 122, 160, 20);
		add(textFieldColeccionNombreFichaContenido);
		textFieldColeccionNombreFichaContenido.setColumns(10);
		
		btnNewButtonColeccionAgregarFichas = new JButton("Agregar");
		btnNewButtonColeccionAgregarFichas.setHorizontalAlignment(SwingConstants.LEADING);
		btnNewButtonColeccionAgregarFichas.setBounds(342, 121, 71, 23);
		add(btnNewButtonColeccionAgregarFichas);
		
		btnNewButtonCrearFicha = new JButton("Crear");
		btnNewButtonCrearFicha.setBounds(172, 247, 105, 27);
		add(btnNewButtonCrearFicha);
		//conexion de boton con controlador
		btnNewButtonCrearFicha.addActionListener(controlador);

	}
}
