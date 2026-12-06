package ies.piobaroja.dam2.accesoadatos.studyapp.vista;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import ies.piobaroja.dam2.accesoadatos.studyapp.controlador.FichaModificarControlador;

public class FichaModificarVista extends JPanel{

	private static final long serialVersionUID = 1L;
	
	private JButton btnNewButtonModificarFicha;
	private FichaModificarControlador controlador;
	
	private JTextField textFieldFichaPreguntaContenido;
	private JTextField textFieldFichaRespuestaContenido;
	
	public FichaModificarVista() {
		setLayout(null);

		JLabel lblNewLabelModificarFicha = new JLabel("Modificar Ficha");
		lblNewLabelModificarFicha.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabelModificarFicha.setBounds(72, 32, 276, 14);
		add(lblNewLabelModificarFicha);
		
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
		
		
		btnNewButtonModificarFicha = new JButton("Modificar");
		btnNewButtonModificarFicha.setBounds(172, 217, 105, 27);
		add(btnNewButtonModificarFicha);
		//conexion de boton con controlador
		btnNewButtonModificarFicha.addActionListener(controlador);
	}
	//Metodos que recogen datos relacionados con más clases que la vista

}
