package ies.piobaroja.dam2.accesoadatos.studyapp.vista;

import javax.swing.JPanel;

import ies.piobaroja.dam2.accesoadatos.studyapp.controlador.FichaCrearControlador;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.Font;

public class FichaCrearVista extends JPanel{

	private static final long serialVersionUID = 1L;
	
	private JButton btnNewButtonCrearFicha;
	private FichaCrearControlador controlador;
	
	private JTextField textFieldFichaPreguntaContenido;
	private JTextField textFieldFichaRespuestaContenido;
	
	
	public FichaCrearVista() {
		setLayout(null);
		

/**
 Ficha(String pregunta, String respuesta) 
 Coleccion(int id_coleccion, String tema, ArrayList<Ficha> fichas) 
 Caja(int numCaja, int periocidad, ArrayList<Ficha> fichas)
 * */
		JLabel lblNewLabelCrearFicha = new JLabel("Crear Ficha");
		lblNewLabelCrearFicha.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabelCrearFicha.setBounds(72, 32, 276, 14);
		add(lblNewLabelCrearFicha);
		
		JLabel lblNewLabelFichaPregunta = new JLabel("Pregunta: ");
		lblNewLabelFichaPregunta.setBounds(72, 97, 105, 14);
		add(lblNewLabelFichaPregunta);
		
		textFieldFichaPreguntaContenido = new JTextField();
		textFieldFichaPreguntaContenido.setBounds(172, 94, 160, 20);
		add(textFieldFichaPreguntaContenido);
		textFieldFichaPreguntaContenido.setColumns(10);
		
		JLabel lblNewLabelFichaRespuesta = new JLabel("Respuesta: ");
		lblNewLabelFichaRespuesta.setBounds(72, 125, 105, 14);
		add(lblNewLabelFichaRespuesta);
		
		textFieldFichaRespuestaContenido = new JTextField();
		textFieldFichaRespuestaContenido.setBounds(172, 122, 160, 20);
		add(textFieldFichaRespuestaContenido);
		textFieldFichaRespuestaContenido.setColumns(10);
		
		
		btnNewButtonCrearFicha = new JButton("Crear");
		btnNewButtonCrearFicha.setBounds(172, 196, 105, 27);
		add(btnNewButtonCrearFicha);
		//conexion de boton con controlador
		btnNewButtonCrearFicha.addActionListener(controlador);

		
	}
}
