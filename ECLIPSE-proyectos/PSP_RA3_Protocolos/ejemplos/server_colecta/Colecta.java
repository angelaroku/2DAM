package server_colecta;

public class Colecta {
	private int cantidad;
	
	public synchronized void addCantidad(int cantidad) {
		while (this.cantidad>2000) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		this.cantidad+=cantidad;
		notifyAll();
	}
	
	public synchronized void sustraerCantidad(int cantidad) {
		while (this.cantidad - cantidad<0) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		this.cantidad-=cantidad;
		notifyAll();
	}
	
	public synchronized int getCantidad() {
		return cantidad;
	}

} 
