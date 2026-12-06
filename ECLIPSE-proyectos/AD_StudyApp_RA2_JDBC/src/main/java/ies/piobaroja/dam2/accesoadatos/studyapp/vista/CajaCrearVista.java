package ies.piobaroja.dam2.accesoadatos.studyapp.vista;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import ies.piobaroja.dam2.accesoadatos.studyapp.controlador.CajaCrearControlador;
import ies.piobaroja.dam2.accesoadatos.studyapp.controlador.ColeccionCrearControlador;

public class CajaCrearVista extends JPanel{
	private static final long serialVersionUID = 1L;
	private JButton btnNewButtonCrearCaja;
	private JButton btnNewButtonCajasAgregarFicha;
	private CajaCrearControlador controlador;

	private JTextField textFieldNumCajaContenido;
	private JTextField textFieldFrecuenciaCajaContenido;
	private JTextField textFieldNombreFichaAgregadaContenido;
	
	public CajaCrearVista() {
		setLayout(null);
		
		JLabel lblNewLabelCrearCaja = new JLabel("Crear Caja");
		lblNewLabelCrearCaja.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabelCrearCaja.setBounds(72, 32, 276, 14);
		add(lblNewLabelCrearCaja);
		
		JLabel lblNewLabelCajaNum = new JLabel("Numero Caja: ");
		lblNewLabelCajaNum.setBounds(72, 97, 105, 14);
		add(lblNewLabelCajaNum);
		
		textFieldNumCajaContenido = new JTextField();
		textFieldNumCajaContenido.setBounds(172, 94, 160, 20);
		add(textFieldNumCajaContenido);
		textFieldNumCajaContenido.setColumns(10);
		
		JLabel lblNewLabelFrecuenciaCaja = new JLabel("Frecuencia:");
		lblNewLabelFrecuenciaCaja.setBounds(72, 125, 105, 14);
		add(lblNewLabelFrecuenciaCaja);
		
		textFieldFrecuenciaCajaContenido = new JTextField();
		textFieldFrecuenciaCajaContenido.setBounds(172, 122, 160, 20);
		add(textFieldFrecuenciaCajaContenido);
		textFieldFrecuenciaCajaContenido.setColumns(10);
		
		JLabel lblNewLabelCajaNombreFichaAgregada = new JLabel("Nombre Ficha:");
		lblNewLabelCajaNombreFichaAgregada.setHorizontalAlignment(SwingConstants.LEFT);
		lblNewLabelCajaNombreFichaAgregada.setBounds(72, 156, 105, 14);
		add(lblNewLabelCajaNombreFichaAgregada);
		
		textFieldNombreFichaAgregadaContenido = new JTextField();
		textFieldNombreFichaAgregadaContenido.setBounds(172, 153, 138, 20);
		add(textFieldNombreFichaAgregadaContenido);
		textFieldNombreFichaAgregadaContenido.setColumns(10);
		
		btnNewButtonCajasAgregarFicha = new JButton("Agregar");
		btnNewButtonCajasAgregarFicha.setBounds(320, 153, 80, 20);
		add(btnNewButtonCajasAgregarFicha);
		
		btnNewButtonCrearCaja = new JButton("Crear");
		btnNewButtonCrearCaja.setBounds(174, 248, 105, 27);
		add(btnNewButtonCrearCaja);
		//conexion de boton con controlador
		btnNewButtonCrearCaja.addActionListener(controlador);

	}
	
	//Metodos que recogen datos relacionados con más clases que la vista

}
