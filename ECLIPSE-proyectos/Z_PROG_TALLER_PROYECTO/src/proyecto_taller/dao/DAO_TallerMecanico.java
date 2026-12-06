package proyecto_taller.dao;

import proyecto_taller.modelo.MenuTallerMecanico;

public class DAO_TallerMecanico {

	private static DAO_TallerMecanico instancia=null;
	private MenuTallerMecanico tallerMecanico; 
	
	private DAO_TallerMecanico() {
		tallerMecanico=new MenuTallerMecanico() ;
	}

	public static DAO_TallerMecanico getInstancia() {
		if (instancia == null) {
			instancia = new DAO_TallerMecanico();
		}
		return instancia;
	}
	
}


/*

public Bloque consultarBloqueDao(String nombreBloque) {
	Bloque bDao =  bibliotecaPropia.consultarBloque(nombreBloque);
	return bDao;
}


public void crearBloqueDao(Bloque bDao) {
	bibliotecaPropia.crearBloque(bDao);
}

public void eliminarBloqueDao(Bloque bDao) {
	bibliotecaPropia.eliminarBloque(bDao.getNombreBloque());		
}

public void modificarBloqueDao(Bloque bDao) {
	bibliotecaPropia.modificarBloque(bDao);
}

 * */

