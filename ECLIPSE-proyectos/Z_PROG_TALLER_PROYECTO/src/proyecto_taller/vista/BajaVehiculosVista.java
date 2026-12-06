package proyecto_taller.vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;

import proyecto_taller.controlador.BajaVehiculosControlador;

import javax.swing.JButton;

public class BajaVehiculosVista extends JPanel{
	private JTextField textFieldMatriculaBajaVehiculos;
	private JButton btnNewButtonBajaVehiculo ;
	
	// controlador
	private BajaVehiculosControlador controlador;
	
	
	public BajaVehiculosVista() {
		setLayout(null);
		
		controlador=new BajaVehiculosControlador();
		
		JLabel lblBajaVehiculos = new JLabel("Baja Vehiculos");
		lblBajaVehiculos.setBounds(228, 41, 142, 17);
		add(lblBajaVehiculos);
		
		JLabel lblNewLabelMatriculaBajaVehiculos = new JLabel("Matricula del vehiculo: ");
		lblNewLabelMatriculaBajaVehiculos.setBounds(90, 96, 209, 17);
		add(lblNewLabelMatriculaBajaVehiculos);
		
		textFieldMatriculaBajaVehiculos = new JTextField();
		textFieldMatriculaBajaVehiculos.setBounds(262, 94, 248, 21);
		add(textFieldMatriculaBajaVehiculos);
		textFieldMatriculaBajaVehiculos.setColumns(10);
		
		btnNewButtonBajaVehiculo = new JButton("Dar de baja");
		btnNewButtonBajaVehiculo.setBounds(228, 307, 105, 27);
		add(btnNewButtonBajaVehiculo);
		btnNewButtonBajaVehiculo.addActionListener(controlador);
	}
}