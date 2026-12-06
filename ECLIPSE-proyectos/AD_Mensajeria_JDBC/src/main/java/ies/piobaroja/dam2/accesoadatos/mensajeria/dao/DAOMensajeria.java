package ies.piobaroja.dam2.accesoadatos.mensajeria.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import ies.piobaroja.dam2.accesoadatos.mensajeria.modelo.Carta;
import ies.piobaroja.dam2.accesoadatos.mensajeria.modelo.Envio;
import ies.piobaroja.dam2.accesoadatos.mensajeria.modelo.Mensajero;
import ies.piobaroja.dam2.accesoadatos.mensajeria.modelo.Paquete;
import ies.piobaroja.dam2.accesoadatos.mensajeria.modelo.TipoEstado;

public class DAOMensajeria {
	
	private static final String url="jdbc:mariadb://localhost:3306/mensajeria";
	private static final String usuario="mensajeria";
	private static final String password="12345678";
	
	private static DAOMensajeria instancia=null;
	private Connection conn;
		
	private DAOMensajeria() {
		try {
			conn=DriverManager.getConnection(url, usuario, password);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static DAOMensajeria getInstancia() {
		if (instancia==null) {
			instancia=new DAOMensajeria();
		}
		return instancia;
	}
	
	public void altaMensajero(String nombre, double sueldo) {
		String query="INSERT into Mensajero(nombre, sueldo) values (?,?)";
		try {
			PreparedStatement pstmt=conn.prepareStatement(query);
			pstmt.setString(1, nombre);
			pstmt.setDouble(2, sueldo);
			pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public Mensajero consultaMensajero(int codigo) {
		Mensajero mensajero=null;
		String query="Select nombre , sueldo  from Mensajero where codigo=?";
		try {
			PreparedStatement pstmt=conn.prepareStatement(query);
			pstmt.setInt(1, codigo);
			ResultSet rs=pstmt.executeQuery();
			String nombre;
			double sueldo;
			while (rs.next()) {
				nombre=rs.getString("nombre");
				sueldo=rs.getDouble("sueldo");
				mensajero=new Mensajero(codigo, nombre,sueldo);
			}
		
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return mensajero;
	}
	
	public boolean bajaMensajero(int codigo) {
		String query="Delete from Mensajero where codigo=?";
		PreparedStatement pstmt;
		try {
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, codigo);
			pstmt.executeUpdate();
			return true;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;

	}
	
	public boolean modificarMensajero(int codigo, String nombre, double sueldo) {
		String query="update Mensajero "+
				"set nombre=? "+
				",sueldo=? "+
				"where codigo=?";
		PreparedStatement pstmt;
		try {
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, nombre);
			pstmt.setDouble(2, sueldo);
			pstmt.setInt(3, codigo);
			pstmt.executeUpdate();
			return true;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
	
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
		
		
		return cartasTabla; */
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
		
		return null;


	}

}
