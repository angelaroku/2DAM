package ies.piobaroja.dam2.accesoadatos.redsocialenlaces.modelo;

public class Carpeta {
	private String nombreCarpeta;
	private String colorCarpeta;
	
	
	public Carpeta(String nombreCarpeta) {
		this.nombreCarpeta = nombreCarpeta;
	}
	public Carpeta(String nombreCarpeta, String colorCarpeta) {
		this.nombreCarpeta = nombreCarpeta;
		this.colorCarpeta = colorCarpeta;
	}


	public String getNombreCarpeta() {
		return nombreCarpeta;
	}
	public void setNombreCarpeta(String nombreCarpeta) {
		this.nombreCarpeta = nombreCarpeta;
	}

	public String getColorCarpeta() {
		return colorCarpeta;
	}
	
	public void setColorCarpeta(String colorCarpeta) {
		this.colorCarpeta = colorCarpeta;
	}
}
