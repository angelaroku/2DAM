package $999_logica_combinada;

public class maximo {
	public static void main(String[] args) {
		int [] numeros = {3, 8, 5,11, 2};
		int maximo = numeros[0];
		
		for(int i = 0; i < numeros.length; i++ ){
			if(numeros[i]>maximo) {
				maximo = numeros[i];
			}
		}
		System.out.println("Numero maximo: "+ maximo);
	}
}
