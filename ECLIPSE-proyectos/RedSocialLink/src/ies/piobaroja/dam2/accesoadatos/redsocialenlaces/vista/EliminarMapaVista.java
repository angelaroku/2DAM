package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista;

import javax.swing.JPanel;
import javax.swing.JTextField;

import javax.swing.JLabel;
import javax.swing.JButton;

public class EliminarMapaVista extends JPanel{

	private static final long serialVersionUID = 1L;
	private JTextField textFieldNombreMapa;
	
	/*private ConsultarMapaControlador controlador;
	private JTextField textField;
	 * */

	public EliminarMapaVista() {
		setLayout(null);
		
		JLabel lblNewLabelIndicacion1 = new JLabel("Para eliminar un mapa escriba el nombre de este");
		lblNewLabelIndicacion1.setBounds(85, 29, 334, 14);
		add(lblNewLabelIndicacion1);
		
		JLabel lblNewLabelNombreMapa = new JLabel("Nombre Mapa: ");
		lblNewLabelNombreMapa.setBounds(38, 67, 92, 14);
		add(lblNewLabelNombreMapa);
		
		textFieldNombreMapa = new JTextField();
		textFieldNombreMapa.setBounds(133, 64, 233, 20);
		add(textFieldNombreMapa);
		textFieldNombreMapa.setColumns(10);
		
		JButton btnNewButtonEliminarMapa = new JButton("Eliminar Mapa");
		btnNewButtonEliminarMapa.setBounds(38, 105, 201, 23);
		add(btnNewButtonEliminarMapa);
		
	}

}