package RA2_hilos;

public class Principal {
	public static void main(String[] args) {
		Fichero f1 = new Fichero("Fichero1");
		Fichero f2 = new Fichero("Fichero2");
		Fichero f3 = new Fichero("Fichero3");
		Fichero f4 = new Fichero("Fichero4");
		
		Thread usuario1 = new Thread(new Usuario("U1", f1, f3));
		Thread usuario2 = new Thread(new Usuario("U2", f1, f2));
		Thread usuario3 = new Thread(new Usuario("U3", f2, f4));
		Thread usuario4 = new Thread(new Usuario("U4", f3, f4));
		
		
		
		usuario1.start();
		usuario2.start();
		usuario3.start();
		usuario4.start();
	}
}
