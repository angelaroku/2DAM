package ventas;

import java.util.ArrayList;
import java.util.List;

public class Venta {
	
	private long id;
	private String fecha;
	private double total;

	
	private List<Producto> productos=new ArrayList<>();
	
	public Venta() {
		
	}
	
	public Venta(String fecha, double total) {
		super();
		this.fecha = fecha;
		this.total = total;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public double getTotal() {
		return total;
	}

	public void setTotal(double total) {
		this.total = total;
	}

	public long getId() {
		return id;
	}
	
	public void addProducto(Producto producto) {
		productos.add(producto);
	}

	@Override
	public String toString() {
		return "Venta [id=" + id + ", fecha=" + fecha + ", total=" + total + "]\n"+
				productos.toString();
	}
	
	
	
	
	
}
