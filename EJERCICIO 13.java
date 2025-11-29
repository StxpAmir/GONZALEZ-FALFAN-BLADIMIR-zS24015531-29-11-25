import java.util.Scanner;
public class Ejercicio13{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		int [][] alumnos= new int [3][4];
		
		for(int i=0;i<12;i++){
			System.out.println("Nivel del alumno " + (i+1) + ", (0-2)");
			int nivel=sc.nextInt();
			System.out.println("Idioma del alumno " + (i+1) + ", (0-3)");
			int idioma=sc.nextInt();
			alumnos[nivel][idioma]++;
		}
	
		System.out.println("\nDistribucion total:");
		for(int[] fila : alumnos){
			for(int dato : fila){
				System.out.print(dato + "  ");	
			}
			System.out.println();
		}
	}
}