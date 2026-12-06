package ies.piobaroja.dam2.accesoadatos.studyapp.vista;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import ies.piobaroja.dam2.accesoadatos.studyapp.controlador.CajaConsultarControlador;
import javax.swing.JTextArea;

public class CajaConsultarVista extends JPanel{

	private JButton btnNewButtonConsultarFicha;
	private CajaConsultarControlador controlador;

	private JTextField textFieldFichaNumCajaContenido;

	private static final long serialVersionUID = 1L;
	private JTextArea textAreaRespuestaCajaArrayFichas;
	private JLabel lblNewLabelRespuestaCajaPeriocidad;
	public CajaConsultarVista() {
		setLayout(null);
		
		JLabel lblNewLabelCrearCaja = new JLabel("Consultar Caja");
		lblNewLabelCrearCaja.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabelCrearCaja.setBounds(72, 32, 276, 14);
		add(lblNewLabelCrearCaja);
		
		JLabel lblNewLabelCajaNum = new JLabel("Numero Caja: ");
		lblNewLabelCajaNum.setBounds(72, 97, 105, 14);
		add(lblNewLabelCajaNum);
		
		textFieldFichaNumCajaContenido = new JTextField();
		textFieldFichaNumCajaContenido.setBounds(172, 94, 160, 20);
		add(textFieldFichaNumCajaContenido);
		textFieldFichaNumCajaContenido.setColumns(10);
		
		
		
		btnNewButtonConsultarFicha = new JButton("Consultar");
		btnNewButtonConsultarFicha.setBounds(148, 135, 105, 27);
		add(btnNewButtonConsultarFicha);
		
		textAreaRespuestaCajaArrayFichas = new JTextArea();
		textAreaRespuestaCajaArrayFichas.setBounds(57, 230, 316, 179);
		add(textAreaRespuestaCajaArrayFichas);
		
		lblNewLabelRespuestaCajaPeriocidad = new JLabel("");
		lblNewLabelRespuestaCajaPeriocidad.setBounds(57, 186, 46, 14);
		add(lblNewLabelRespuestaCajaPeriocidad);
		//conexion de boton con controlador
		btnNewButtonConsultarFicha.addActionListener(controlador);

	}
	
	//Metodos que recogen datos relacionados con más clases que la vista

}
