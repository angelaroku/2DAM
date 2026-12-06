package ies.piobaroja.dam2.accesoadatos.studyapp.vista;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import ies.piobaroja.dam2.accesoadatos.studyapp.controlador.CajaEliminarControlador;

public class CajaEliminarVista extends JPanel{

	private JButton btnNewButtonEliminarCaja;
 	private CajaEliminarControlador controlador;
 	
	private JTextField textFieldFichaNumCajaContenido;

 	

	private static final long serialVersionUID = 1L;
	public CajaEliminarVista() {
		setLayout(null);
		
		JLabel lblNewLabelCrearCaja = new JLabel("Eliminar Caja");
		lblNewLabelCrearCaja.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabelCrearCaja.setBounds(72, 32, 276, 14);
		add(lblNewLabelCrearCaja);
		
		JLabel lblNewLabelCajaNumero = new JLabel("Numero Caja: ");
		lblNewLabelCajaNumero.setBounds(72, 97, 105, 14);
		add(lblNewLabelCajaNumero);
		
		textFieldFichaNumCajaContenido = new JTextField();
		textFieldFichaNumCajaContenido.setBounds(172, 94, 160, 20);
		add(textFieldFichaNumCajaContenido);
		textFieldFichaNumCajaContenido.setColumns(10);
		
		
		
		
		btnNewButtonEliminarCaja = new JButton("Eliminar");
		btnNewButtonEliminarCaja.setBounds(172, 196, 105, 27);
		add(btnNewButtonEliminarCaja);
		//conexion de boton con controlador
		btnNewButtonEliminarCaja.addActionListener(controlador);

	}
	
	//Metodos que recogen datos relacionados con más clases que la vista

}
