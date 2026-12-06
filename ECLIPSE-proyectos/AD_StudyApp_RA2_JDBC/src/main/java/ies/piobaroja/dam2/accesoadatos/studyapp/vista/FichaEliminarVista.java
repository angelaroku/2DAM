package ies.piobaroja.dam2.accesoadatos.studyapp.vista;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import ies.piobaroja.dam2.accesoadatos.studyapp.controlador.FichaEliminarControlador;


public class FichaEliminarVista extends JPanel{
	private static final long serialVersionUID = 1L;
	
	private JButton btnNewButtonEliminarFicha ;
	private FichaEliminarControlador controlador;
	
	private JTextField textFieldFichaPreguntaContenido;
	
	public FichaEliminarVista() {
		setLayout(null);

		JLabel lblNewLabelEliminarFicha = new JLabel("Eliminar Ficha");
		lblNewLabelEliminarFicha.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabelEliminarFicha.setBounds(72, 32, 276, 14);
		add(lblNewLabelEliminarFicha);
		
		JLabel lblNewLabelFichaPregunta = new JLabel("Pregunta: ");
		lblNewLabelFichaPregunta.setBounds(72, 97, 105, 14);
		add(lblNewLabelFichaPregunta);
		
		textFieldFichaPreguntaContenido = new JTextField();
		textFieldFichaPreguntaContenido.setBounds(172, 94, 160, 20);
		add(textFieldFichaPreguntaContenido);
		textFieldFichaPreguntaContenido.setColumns(10);
		

		btnNewButtonEliminarFicha = new JButton("Eliminar");
		btnNewButtonEliminarFicha.setBounds(172, 196, 105, 27);
		add(btnNewButtonEliminarFicha);
		//conexion de boton con controlador
		btnNewButtonEliminarFicha.addActionListener(controlador);

		
	}
	//Metodos que recogen datos relacionados con más clases que la vista

}
