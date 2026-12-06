package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.dao.DAORedSocialEnlaces;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.Bloque;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.ConsultarBloqueVista;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.ModificarBloqueVista;

public class ConsultarBloqueControlador implements ActionListener {

	private ConsultarBloqueVista vistaConsultaControlador;
	private DAORedSocialEnlaces daoControlador = DAORedSocialEnlaces.getInstancia();
	private ModificarBloqueVista vistaControladorModificar;

	// para consultar
	public ConsultarBloqueControlador(ConsultarBloqueVista vistaConsultaControlador) {
		this.vistaConsultaControlador = vistaConsultaControlador;
	}

	// para ModificarVista
	public ConsultarBloqueControlador(ModificarBloqueVista vista) {
		this.vistaControladorModificar = vista;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		System.out.println("Controlador consulta Bloques");

		String nombreBloque = (vistaConsultaControlador != null)
				? vistaConsultaControlador.getNombreConsultarBloqueVista()
				: vistaControladorModificar.getNombreOriginalBloque();

		// VALIACIONES
		if (nombreBloque.equals("")) {
			if (vistaConsultaControlador != null)
				vistaConsultaControlador.ERROR("Debes escribir un nombre de bloque para consultar.");
			else
				vistaControladorModificar.ERROR("Debes escribir un nombre de bloque para consultar.");

		}

		Bloque bloqueControlador = daoControlador.consultarBloqueDao(nombreBloque);

		if (bloqueControlador == null) {
			if (vistaConsultaControlador != null)
				vistaConsultaControlador.ERROR("No existe un bloque con ese nombre");
			else
				vistaControladorModificar.ERROR("No existe un bloque con ese nombre");
		} else {
			if (vistaConsultaControlador != null) {
				// separo el resultado de enlaces + luego se añade al general
				ArrayList<String> enlaces = bloqueControlador.getEnlaces();
				String resultadoEnlaces = "";
				int contador = 0;
				for (int i = 0; i < enlaces.size(); i++) {
					String enlace = enlaces.get(i);
					if (enlace != null) {
						contador++;
						resultadoEnlaces += "Enlace numero " + contador + ": " + enlace + "\n";
					}
				}
				// VISTA DEL RESULTADO GENERAL + previo resultadoEnlaces
				String resultadoConsulta = "Nombre del Bloque: " + bloqueControlador.getNombreBloque() + "\n"
						+ "Tiene estos enlaces:  \n" + resultadoEnlaces;

				// Mostramos en la vista con el metodo resultado consulta
				vistaConsultaControlador.setConsultaResultadoBloqueVista(resultadoConsulta);

			} else if (vistaControladorModificar != null) {
				vistaControladorModificar.setDatosOriginalesBloquesVista(bloqueControlador);
			}
		}

	}
}
