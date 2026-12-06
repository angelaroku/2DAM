package ies.piobaroja.dam2.accesoadatos.studyapp.vista;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import ies.piobaroja.dam2.accesoadatos.studyapp.controlador.ColeccionConsultarControlador;
import javax.swing.JTextPane;
import javax.swing.JTextArea;

public class ColeccionConsultarVista extends JPanel{
	private static final long serialVersionUID = 1L;

	private JButton btnNewButtonConsultarFicha;
	private ColeccionConsultarControlador controlador;
	
	private JTextField textFieldColeccionTemaContenido;

	public ColeccionConsultarVista() {
		setLayout(null);

		JLabel lblNewLabelConsultarColeccion = new JLabel("Consultar Coleccion");
		lblNewLabelConsultarColeccion.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabelConsultarColeccion.setBounds(72, 32, 276, 14);
		add(lblNewLabelConsultarColeccion);
		
		JLabel lblNewLabelColeccionTema = new JLabel("Tema: ");
		lblNewLabelColeccionTema.setBounds(72, 97, 105, 14);
		add(lblNewLabelColeccionTema);

		textFieldColeccionTemaContenido = new JTextField();
		textFieldColeccionTemaContenido.setBounds(172, 94, 160, 20);
		add(textFieldColeccionTemaContenido);
		textFieldColeccionTemaContenido.setColumns(10);
		
		btnNewButtonConsultarFicha = new JButton("Consultar");
		btnNewButtonConsultarFicha.setBounds(161, 135, 105, 27);
		add(btnNewButtonConsultarFicha);
		
		JTextArea textAreaRespuestaColeccionArrayFichas = new JTextArea();
		textAreaRespuestaColeccionArrayFichas.setBounds(72, 188, 316, 179);
		add(textAreaRespuestaColeccionArrayFichas);
		//conexion de boton con controlador
		btnNewButtonConsultarFicha.addActionListener(controlador);
	}
}


	
