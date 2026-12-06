package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JEditorPane;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import java.awt.Color;
import java.awt.SystemColor;
import java.awt.Font;
import javax.swing.JButton;

public class CrearMapaVista extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField textField;

	public CrearMapaVista() {
		setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Aquí podrás crear un nuevo mapa. Puedes guardarlo sin editarlo.");
		lblNewLabel.setBounds(31, 30, 458, 14);
		add(lblNewLabel);
		
		textField = new JTextField();
		textField.setBounds(131, 52, 200, 20);
		add(textField);
		textField.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Nombre del Mapa: ");
		lblNewLabel_1.setBounds(31, 55, 112, 14);
		add(lblNewLabel_1);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(211, 211, 211));
		panel.setBounds(26, 109, 489, 136);
		add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel_7 = new JLabel("Si vas a continuar editando tu mapa, recuerda los elementos de un mapa: ");
		lblNewLabel_7.setBounds(32, 84, 457, 14);
		add(lblNewLabel_7);
		
		JLabel lblNewLabel_2 = new JLabel("Uniones");
		lblNewLabel_2.setBounds(208, 11, 45, 15);
		lblNewLabel_2.setFont(new Font("Verdana", Font.PLAIN, 11));
		panel.add(lblNewLabel_2);
		
		JTextPane txtpnCuadrosDeTexto = new JTextPane();
		txtpnCuadrosDeTexto.setBounds(354, 37, 102, 61);
		panel.add(txtpnCuadrosDeTexto);
		txtpnCuadrosDeTexto.setFont(new Font("Verdana", Font.ITALIC, 11));
		txtpnCuadrosDeTexto.setBackground(new Color(255, 255, 224));
		txtpnCuadrosDeTexto.setText("Podrás agregar texto aquí");
		
		JLabel lblNewLabel_3 = new JLabel("Secciones");
		lblNewLabel_3.setFont(new Font("Verdana", Font.PLAIN, 11));
		lblNewLabel_3.setBounds(38, 11, 68, 14);
		panel.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Cuadros de texto");
		lblNewLabel_4.setBounds(349, 12, 107, 14);
		panel.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("________ ");
		lblNewLabel_5.setFont(new Font("Verdana", Font.BOLD, 11));
		lblNewLabel_5.setBounds(203, 25, 68, 14);
		panel.add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("Bloques enlazados");
		lblNewLabel_6.setBounds(193, 50, 114, 14);
		panel.add(lblNewLabel_6);
		
		JEditorPane dtrpnSecciones = new JEditorPane();
		dtrpnSecciones.setBounds(23, 37, 102, 75);
		panel.add(dtrpnSecciones);
		dtrpnSecciones.setFont(new Font("Verdana", Font.PLAIN, 11));
		dtrpnSecciones.setBackground(SystemColor.activeCaption);
		
		JButton btnNewButton = new JButton("Bloque de enlaces");
		btnNewButton.setBackground(new Color(173, 216, 230));
		btnNewButton.setForeground(new Color(0, 0, 139));
		btnNewButton.setFont(new Font("Verdana", Font.ITALIC, 11));
		btnNewButton.setBounds(153, 75, 165, 23);
		panel.add(btnNewButton);
		
		
		JButton btnNewButton_1 = new JButton("Continuar editando mi mapa");
		btnNewButton_1.setBounds(307, 266, 208, 23);
		add(btnNewButton_1);
		
		JButton btnNewButtonGuardarMapa = new JButton("Guardar Mapa");
		btnNewButtonGuardarMapa.setBounds(353, 51, 162, 23);
		add(btnNewButtonGuardarMapa);
		// TODO Auto-generated constructor stub
	}
}
