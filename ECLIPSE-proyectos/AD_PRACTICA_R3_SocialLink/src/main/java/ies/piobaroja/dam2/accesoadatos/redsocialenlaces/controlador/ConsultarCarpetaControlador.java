package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.dao.DAORedSocialEnlaces;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo.Carpeta;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.ConsultarCarpetaVista;
import ies.piobaroja.dam2.accesoadatos.redsocialenlaces.vista.ModificarCarpetaVista;

public class ConsultarCarpetaControlador implements ActionListener{

	private ConsultarCarpetaVista vistaConsultaControlador;
	private DAORedSocialEnlaces daoControlador=DAORedSocialEnlaces.getInstancia();
	private ModificarCarpetaVista vistaModificar;
	
	//constructor para CONSULTAR
	public ConsultarCarpetaControlador(ConsultarCarpetaVista vistaConsultaControlador) {
		this.vistaConsultaControlador= vistaConsultaControlador;
	}
	
	//constructor para MODIFICAR
	public ConsultarCarpetaControlador(ModificarCarpetaVista vistaModificar) {
		this.vistaModificar= vistaModificar;
	}


	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		System.out.println("Controlador consulta Carpetas");
		
		//RECOJO DATOS DIFERENTES POR CADA USO(CONSULTA O MODIFICACION)
		String nombreCarpeta="";
		if (vistaConsultaControlador !=null ) {
			nombreCarpeta = vistaConsultaControlador.getNombreConsultarCarpetaVista();
		}else {
			nombreCarpeta = vistaModificar.getNombreOriginalCarpeta();
		}
		
		
		//VALIACIONES (CONSULTAR O MODIFICAR)
		if (nombreCarpeta.equals("")) {
				if (vistaConsultaControlador !=null ) {
					vistaConsultaControlador.ERROR("Debes escribir un nombre de carpeta para consultar.");
				}else {
					vistaModificar.ERROR("Debes escribir un nombre de carpeta para cargar los datos.");
				}
		}
		
		
		Carpeta carpetaControlador = daoControlador.consultarCarpetaDao(nombreCarpeta);
		
		if (carpetaControlador == null) {
			if(vistaConsultaControlador !=null ) {
				vistaConsultaControlador.ERROR("No existe una carpeta con ese nombre");
			} else {
				vistaModificar.ERROR("No existe una carpeta con ese nombre");
			}
			
		} else {
			//VISTA DEL RESULTADO
			if(vistaConsultaControlador !=null ) {
				 String resultadoConsulta = "Nombre de la Carpeta: " + carpetaControlador.getNombreCarpeta() + "\n";
		            if (carpetaControlador.getColorCarpeta() != null) {
		            	resultadoConsulta += "Color: " + carpetaControlador.getColorCarpeta().toString() + "\n";
		            } else {
		            	resultadoConsulta += "Color: no asignado\n";
		            }
		            // resultado a vista consultar
		            vistaConsultaControlador.setConsultaResultadoCarpetaVista(resultadoConsulta);
				
			} else {
				 // resultado a vista modificar
				vistaModificar.setDatosOriginalesCarpetaVista(carpetaControlador);
			}
         
         }
	}

}
