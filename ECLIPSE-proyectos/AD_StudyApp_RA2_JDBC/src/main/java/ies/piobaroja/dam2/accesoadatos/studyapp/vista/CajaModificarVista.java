package ies.piobaroja.dam2.accesoadatos.studyapp.vista;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import ies.piobaroja.dam2.accesoadatos.studyapp.controlador.CajaModificarControlador;

public class CajaModificarVista extends JPanel{

	private JButton btnNewButtonModificarFicha;
 	private CajaModificarControlador controlador;

	private static final long serialVersionUID = 1L;
	public CajaModificarVista() {
		setLayout(null);
		
		JLabel lblNewLabelCrearCaja = new JLabel("Modificar Caja");
		lblNewLabelCrearCaja.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabelCrearCaja.setBounds(72, 32, 276, 14);
		add(lblNewLabelCrearCaja);
		
		JLabel lblNewLabelCajaNum = new JLabel("Numero Caja: ");
		lblNewLabelCajaNum.setBounds(72, 97, 105, 14);
		add(lblNewLabelCajaNum);

		JTextField textFieldNumCajaContenido = new JTextField();
		textFieldNumCajaContenido.setBounds(172, 94, 160, 20);
		add(textFieldNumCajaContenido);
		textFieldNumCajaContenido.setColumns(10);
		
		JLabel lblNewLabelFrecuenciaCaja = new JLabel("Frecuencia:");
		lblNewLabelFrecuenciaCaja.setBounds(72, 125, 105, 14);
		add(lblNewLabelFrecuenciaCaja);
		
		JTextField textFieldFichaFrecuenciaCajaContenido = new JTextField();
		textFieldFichaFrecuenciaCajaContenido.setBounds(172, 122, 160, 20);
		add(textFieldFichaFrecuenciaCajaContenido);
		textFieldFichaFrecuenciaCajaContenido.setColumns(10);
		
		JLabel lblNewLabelCajaNombreFichaAgregada = new JLabel("Nombre Ficha:");
		lblNewLabelCajaNombreFichaAgregada.setHorizontalAlignment(SwingConstants.LEFT);
		lblNewLabelCajaNombreFichaAgregada.setBounds(72, 171, 105, 14);
		add(lblNewLabelCajaNombreFichaAgregada);
		
		JTextField textFieldNombreFichaAgregadaContenido = new JTextField();
		textFieldNombreFichaAgregadaContenido.setBounds(173, 168, 138, 20);
		add(textFieldNombreFichaAgregadaContenido);
		textFieldNombreFichaAgregadaContenido.setColumns(10);
		
		JButton btnNewButtonCajasAgregarFicha = new JButton("Agregar");
		btnNewButtonCajasAgregarFicha.setBounds(321, 168, 80, 20);
		add(btnNewButtonCajasAgregarFicha);
		
		
		
		
		
		btnNewButtonModificarFicha = new JButton("Modificar");
		btnNewButtonModificarFicha.setBounds(172, 247, 105, 27);
		add(btnNewButtonModificarFicha);
		
		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.setBounds(321, 201, 80, 20);
		add(btnEliminar);
		//conexion de boton con controlador
		btnNewButtonModificarFicha.addActionListener(controlador);

	}
	
	//Metodos que recogen datos relacionados con más clases que la vista

}
