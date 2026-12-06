package ies.piobaroja.dam2.accesoadatos.studyapp.vista;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import ies.piobaroja.dam2.accesoadatos.studyapp.controlador.FichaConsultarControlador;
import javax.swing.JTextArea;

public class FichaConsultarVista extends JPanel{
	private static final long serialVersionUID = 1L;
	
	private JButton btnNewButtonConsultarFicha;
	private FichaConsultarControlador controlador;

	private JTextField textFieldFichaPreguntaContenido;
	private JTextArea textAreaRespuestaFichaRespuesta;

	
	public FichaConsultarVista() {
		setLayout(null);
		
		JLabel lblNewLabelConsultarFicha = new JLabel("Consultar Ficha");
		lblNewLabelConsultarFicha.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabelConsultarFicha.setBounds(72, 32, 276, 14);
		add(lblNewLabelConsultarFicha);
		
		JLabel lblNewLabelFichaPregunta = new JLabel("Pregunta: ");
		lblNewLabelFichaPregunta.setBounds(72, 97, 105, 14);
		add(lblNewLabelFichaPregunta);
		
		textFieldFichaPreguntaContenido = new JTextField();
		textFieldFichaPreguntaContenido.setBounds(172, 94, 160, 20);
		add(textFieldFichaPreguntaContenido);
		textFieldFichaPreguntaContenido.setColumns(10);
		
		btnNewButtonConsultarFicha = new JButton("Consultar");
		btnNewButtonConsultarFicha.setBounds(149, 138, 105, 27);
		add(btnNewButtonConsultarFicha);
		
		textAreaRespuestaFichaRespuesta = new JTextArea();
		textAreaRespuestaFichaRespuesta.setBounds(78, 205, 316, 179);
		add(textAreaRespuestaFichaRespuesta);
		//conexion de boton con controlador
		btnNewButtonConsultarFicha.addActionListener(controlador);

		
	}
	
	//Metodos que recogen datos relacionados con más clases que la vista
	

}
