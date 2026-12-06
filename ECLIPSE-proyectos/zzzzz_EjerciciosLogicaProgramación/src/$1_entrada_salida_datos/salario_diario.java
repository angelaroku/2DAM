package $1_entrada_salida_datos;

import java.util.Scanner;

/*Programa que calcula el salario diario de un usuario.
 - Se pide al usuario nº horas trajadas y coste por hora
 - Se muestra por pantalla la paga total que le corresponde al usuario
 */
public class salario_diario {
	public static void main(String[] args) {
		System.out.println("Este programa calculará su salario diario");
		
		System.out.print("Introduzca el nº de horas trabjadas:");
		Scanner sc = new Scanner(System.in);
		sc.nextInt();
		System.out.print("Señale el precio de la hora:");
		Scanner sc2 = new Scanner(System.in);
		sc2.nextDouble();
		

		
	}
}
