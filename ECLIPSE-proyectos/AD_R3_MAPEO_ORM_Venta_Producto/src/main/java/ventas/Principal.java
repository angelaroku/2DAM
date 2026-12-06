package ventas;

import java.util.Scanner;

import javax.persistence.EntityManager;

import java.util.List;

public class Principal {

	private static EntityManager em;
	
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		String menu="1-Alta producto\n"+
				"2-Alta venta\n"+
				"3-Asignar producto-venta\n"+
				"4-Baja venta por id\n"+
				"5-Mostrar ventas por anno\n"+
				"6-Mostrar productos sin venta\n"+
				"7-Mostrar ventas con importe superior a uno dado\n"+
				"8-Dar de baja ventas inferiores a una fecha\n"+
				"-1-Salir\n";
		init();
		int opcion=0;
		String nombreProducto="";
		double precio;
		double total;
		long idProducto;
		long idVenta;
		double importe;
		String anno="";
		
		// Antes
		String dni="";
		String nombreDep="";
		String fecha="";
		
		
		do {
			System.out.println("Introduce opcion:");
			opcion=sc.nextInt();
			switch(opcion) {
			case 1:
				System.out.println("Introduce un nombre del producto:");
				nombreProducto=sc.next();
				System.out.println("Introduce el precio:");
				precio=sc.nextDouble();				
				altaProducto(nombreProducto,precio);
				break;
			case 2:
				System.out.println("Introduce una fecha(YYYYMMDD):");
				fecha=sc.next();
				System.out.println("Introduce el total:");
				total=sc.nextDouble();
				altaVenta(fecha,total);
				break;
			case 3:
				System.out.println("Introduce id venta:");
				idVenta=sc.nextLong();
				System.out.println("Introduce id producto:");
				idProducto=sc.nextLong();
				asignarVentaProducto(idVenta,idProducto);
				break;
			case 4:
				System.out.println("Introduce id venta:");
				idVenta=sc.nextLong();
				bajaVenta(idVenta);
				break;
			case 5:
				System.out.println("Introducir anno:");
				anno=sc.next();
				System.out.println(mostrarVentasPorAnno(anno).toString());
				break;
			case 6:	
				System.out.println(mostrarProductoSinVenta());
				break;
			case 7:
				System.out.println("Dame un importe:");
				importe=sc.nextDouble();
				System.out.println(mostrarVentasMayores(importe));
				break;
			case 8:
				System.out.println("Introduce una fecha(YYYYMMDD):");
				fecha=sc.next();
				System.out.println("Se han dado de bajo "+
						bajaVenta(fecha)+" registro(s).");
				break;	
			default:
				System.out.println("Opción incorrecta");
				System.out.println(menu);;
			}			
			
		} while(opcion!=-1);
		
	}
	


	//TODO 4
	static void  init() {
	}
	
	// TODO 5
	private static void altaProducto(String nombreProducto, double precio) {
		
	}
	
	//TODO 6
	private static void altaVenta(String fecha, double total) {
	}

	//TODO 7
	private static void asignarVentaProducto(long idVenta, long idProducto) {
		
	}

	// TODO 8
	private static void bajaVenta(long idVenta) {
		
	}

	//TODO 9
	private static List<Venta> mostrarVentasPorAnno(String anno) {
		return null;		
	}

	//TODO 10
	private static List<Producto> mostrarProductoSinVenta() {
		// TODO Auto-generated method stub
		return null;
	}

	//TODO 11
	private static List<Venta> mostrarVentasMayores(double importe) {
		// TODO Auto-generated method stub
		return null;	
	}
	
	
	//TODO 11
	private static int bajaVenta(String fecha) {
		// TODO Auto-generated method stub
		
		return 0;		
	}
	
	private static  List<Venta> obtenerVentas() {
		return null;
	}
	
	
	public static List<Producto> obtenerProductos() {
		return null;
	}
	


}
