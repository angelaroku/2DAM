package ies.piobaroja.dam2.accesoadatos.studyapp.dao;

import java.sql.Array;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import ies.piobaroja.dam2.accesoadatos.studyapp.modelo.Caja;
import ies.piobaroja.dam2.accesoadatos.studyapp.modelo.Coleccion;
import ies.piobaroja.dam2.accesoadatos.studyapp.modelo.Ficha;
import ies.piobaroja.dam2.accesoadatos.studyapp.modelo.StudyApp;

public class DAO_StudyApp {
	private static final String url="jdbc:mariadb://localhost:3306/study_app";
	private static final String usuario="root";
	private static final String password="";
	
	
	private static DAO_StudyApp instancia=null;
	private StudyApp studyApp;
	private Connection conn;
	
	private DAO_StudyApp() {
		try {
			conn=DriverManager.getConnection(url, usuario, password);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static DAO_StudyApp getInstancia() {
		if (instancia==null) {
			instancia=new DAO_StudyApp();
		}
		return instancia;
	}
	
	//CRUD --> Ficha | Caja | Colecciones 
	
	public void altaFicha(String pregunta, String respuesta) {
		String query="INSERT into Ficha(pregunta, respuesta) values (?,?)";
		try {
			PreparedStatement pstmt=conn.prepareStatement(query);
			pstmt.setString(1, pregunta);
			pstmt.setString(2, respuesta);
			pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void altaCaja(int numCaja, int periocidad, ArrayList<Ficha> fichas) {
		String query="INSERT into Caja(numCaja, periocidad,fichas) values (?,?,?)";
		try {
			PreparedStatement pstmt=conn.prepareStatement(query);
			pstmt.setInt(1, numCaja);
			pstmt.setInt(2, periocidad);
			pstmt.setArray(3, (Array) fichas);
			pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	

	public void altaColecciones(int id_coleccion, String tema, ArrayList<Ficha> fichas) {
		String query="INSERT into Coleccion(id_coleccion, tema,fichas) values (?,?,?)";
		try {
			PreparedStatement pstmt=conn.prepareStatement(query);
			pstmt.setInt(1, id_coleccion);
			pstmt.setString(2, tema);
			pstmt.setArray(3, (Array) fichas);
			pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public boolean bajaFicha(String pregunta) {
		String query="Delete from Ficha where pregunta=?";
		PreparedStatement pstmt;
		try {
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, pregunta);
			pstmt.executeUpdate();
			return true;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;

	}
	
	public boolean bajaCaja(int numCaja) {
		String query="Delete from Caja where int numCaja=?";
		PreparedStatement pstmt;
		try {
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, numCaja);
			pstmt.executeUpdate();
			return true;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;

	}
	
	public boolean bajaColeccion(int id_coleccion) {
		String query="Delete from Coleccion where int id_coleccion=?";
		PreparedStatement pstmt;
		try {
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, id_coleccion);
			pstmt.executeUpdate();
			return true;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;

	}
	

	public Ficha consultaFicha(String pregunta) {
		Ficha ficha=null;
		String query="Select pregunta , respuesta  from Ficha where pregunta=?";
		try {
			PreparedStatement pstmt=conn.prepareStatement(query);
			pstmt.setString(1, pregunta);
			ResultSet rs=pstmt.executeQuery();
			String respuesta;
			double sueldo;
			while (rs.next()) {
				respuesta=rs.getString("respuesta");
				ficha=new Ficha(pregunta, respuesta);
			}
		
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return ficha;
	}
	
	public Caja consultaCaja(int numCaja) {
		Caja caja=null;
		String query="Select numCaja , periocidad, fichas  from Caja where numCaja=?";
		try {
			PreparedStatement pstmt=conn.prepareStatement(query);
			pstmt.setInt(1, numCaja);
			ResultSet rs=pstmt.executeQuery();
			int periocidad;
			ArrayList<Ficha> fichas;
			while (rs.next()) {
				periocidad=rs.getInt("periocidad");
				fichas=(ArrayList<Ficha>) rs.getArray("fichas");
				caja=new Caja(numCaja, periocidad, fichas);
			}
		
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return caja;
	}
	
	
	public Coleccion consultaColeccion(int id_coleccion) {
		Coleccion coleccion=null;
		String query="Select id_coleccion , tema, fichas  from Coleccion where id_coleccion=?";
		try {
			PreparedStatement pstmt=conn.prepareStatement(query);
			pstmt.setInt(1, id_coleccion);
			ResultSet rs=pstmt.executeQuery();
			String tema;
			ArrayList<Ficha> fichas;
			
			while (rs.next()) {
				tema=rs.getString("tema");
				fichas=(ArrayList<Ficha>) rs.getArray("fichas");
				coleccion=new Coleccion(id_coleccion, tema , fichas);
			}
	
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return coleccion;
	}
	
	public boolean modificarFicha(String pregunta, String respuesta) {
		String query="update Ficha "+
				"set respuesta=? "+
				"where pregunta=?";
		PreparedStatement pstmt;
		try {
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, respuesta);
			pstmt.setString(2, pregunta);
			pstmt.executeUpdate();
			return true;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
	

	public boolean modificarCaja(int numCaja, int periocidad, ArrayList<Ficha> fichas) {
		String query="update Caja "+
				"set periocidad=? "+
				"set fichas=? "+
				"where pregunta=?";
		PreparedStatement pstmt;
		try {
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, periocidad);
			pstmt.setArray(2, (Array) fichas);
			pstmt.setInt(3, numCaja);
			pstmt.executeUpdate();
			return true;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
	

	public boolean modificarColeccion(int id_coleccion, String tema, ArrayList<Ficha> fichas) {
		String query="update Coleccion "+
				"set tema=? "+
				"set fichas=? "+
				"where pregunta=?";
		PreparedStatement pstmt;
		try {
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, tema);
			pstmt.setArray(2, (Array) fichas);
			pstmt.setInt(3, id_coleccion);
			pstmt.executeUpdate();
			return true;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
	
	/*
	
	codigo probable para consultar arraylist?
	public String[][] consultarCartas(int tipo) {
		System.out.println("Consulta de cartas");
		String query="Select codigo, fecha, direccionOrigen, direccionDestino, precio, tipoEstadoEnvio "+
				"from Envio  where precio is not null "+
				" and tipoEstadoEnvio = ?";
		PreparedStatement pstmt;
		
		try {
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, tipo);
			ResultSet rs=pstmt.executeQuery();
			ArrayList<String[]> filas=new ArrayList<>(); 
			String[] columnas=new String[5];
			while (rs.next()) {
				columnas[0]=String.valueOf(rs.getInt(1));
				columnas[1]=rs.getString(2);
				columnas[2]=rs.getString(3);
				columnas[3]=rs.getString(4);
				columnas[4]=String.valueOf(rs.getDouble(5));
				filas.add(columnas);
			}
			String[][] cartasTabla=new String[filas.size()][5];
			for (int i=0; i<filas.size();i++) {
				cartasTabla[i]=filas.get(i);
			}
			
			return cartasTabla;
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	*/	
		
	
	
	/*
	
	public boolean altaCarta(String fecha, String origen, String destino, double precio) {
		System.out.println("Dao: Alta carta");
		Envio e=new Carta(fecha,origen,destino, TipoEstado.EN_ESPERA,precio);
		return true;
	}
	
	public boolean altaPaquete(String fecha, String origen, String destino, double peso, double precioKilo) {
		System.out.println("Dao: Alta paquete");
		Envio e=new Paquete(fecha,origen,destino, TipoEstado.EN_ESPERA,peso,precioKilo);

		return true;
	}
	
	public boolean asignarEnvio(int codigoE, int codigoM) {
		Envio e=null;
		Mensajero m=null;;
		return true;
	}
	
	public String[][] consultarCartas(int tipo) {
		System.out.println("Consulta de cartas");
		String query="Select codigo, fecha, direccionOrigen, direccionDestino, precio, tipoEstadoEnvio "+
				"from Envio  where precio is not null "+
				" and tipoEstadoEnvio = ?";
		PreparedStatement pstmt;
		
		try {
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, tipo);
			ResultSet rs=pstmt.executeQuery();
			ArrayList<String[]> filas=new ArrayList<>(); 
			String[] columnas=new String[5];
			while (rs.next()) {
				columnas[0]=String.valueOf(rs.getInt(1));
				columnas[1]=rs.getString(2);
				columnas[2]=rs.getString(3);
				columnas[3]=rs.getString(4);
				columnas[4]=String.valueOf(rs.getDouble(5));
				filas.add(columnas);
			}
			String[][] cartasTabla=new String[filas.size()][5];
			for (int i=0; i<filas.size();i++) {
				cartasTabla[i]=filas.get(i);
			}
			
			return cartasTabla;
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		
		
/*		Query query=em.createQuery(jpql);
		query.setParameter("tipo", 
				tipo==0?TipoEstado.EN_ESPERA:(tipo==1?TipoEstado.ASIGNADO:
					TipoEstado.ENTREGADO));
		List<Carta> cartas=query.getResultList();
		System.out.println("Tamano: "+cartas.size());
		String[][] cartasTabla=new String[cartas.size()][5];
		for (int i=0; i <cartas.size(); i++) {
			cartasTabla[i][0]=String.valueOf(cartas.get(i).getCodigo());
			cartasTabla[i][1]=cartas.get(i).getFecha();
			cartasTabla[i][2]=cartas.get(i).getDireccionOrigen();
			cartasTabla[i][3]=cartas.get(i).getDireccionDestino();
			cartasTabla[i][4]=String.valueOf(cartas.get(i).getPrecio());
		}
		
		
		return cartasTabla; */ /*
		return null;
	}
	
	public String[][] consultarPaquetes(int tipo) {
		/*System.out.println("Consulta paquetes");
		String jpql="Select c from Paquete c where TipoEstadoEnvio=:tipo";
		Query query=em.createQuery(jpql);
		query.setParameter("tipo", 
				tipo==0?TipoEstado.EN_ESPERA:(tipo==1?TipoEstado.ASIGNADO:
					TipoEstado.ENTREGADO));
		List<Paquete> paquetes=query.getResultList();
		String[][] paquetesTabla=new String[paquetes.size()][6];
		for (int i=0; i <paquetes.size(); i++) {
			paquetesTabla[i][0]=String.valueOf(paquetes.get(i).getCodigo());
			paquetesTabla[i][1]=paquetes.get(i).getFecha();
			paquetesTabla[i][2]=paquetes.get(i).getDireccionOrigen();
			paquetesTabla[i][3]=paquetes.get(i).getDireccionDestino();
			paquetesTabla[i][4]=String.valueOf(paquetes.get(i).getPeso());
			paquetesTabla[i][5]=String.valueOf(paquetes.get(i).getPrecioKilo());
		}
		return paquetesTabla; */
		/*
		return null; 


	}
	  
	 */
	
	
}
