package RA2_hilos;

public class Usuario implements Runnable {
	private String nombre;
	private Fichero f1,f2;
	

	public Usuario(String nombre, Fichero f1, Fichero f2) {
		this.nombre = nombre;
		this.f1 = f1;
		this.f2 = f2;
	}


	@Override
	public void run() {
		// TODO Auto-generated method stub
		
		//quedrame con el recurso
		synchronized(f1) {
			System.out.println("El usuario" +nombre +
					" tiene el fichero"+ f1.getNombre());
			
			synchronized(f2) {
				System.out.println("El usuario" +nombre +
						" tiene el fichero"+ f2.getNombre());
			
				
				//10 segundos
				try {
					Thread.sleep(10000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		
		System.out.println(nombre + " termina.");
		
	}

}
