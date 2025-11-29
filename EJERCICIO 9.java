import java.util.Scanner;
public class Ejercicio9{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		float promedio=0,calificacion[];
		calificacion = new float[7];
		System.out.println("Coloque las calificaciones de los estudiantes");
		System.out.println("Estudiante 1");
		calificacion[1]=sc.nextFloat();
		System.out.println("Estudiante 2");
		calificacion[2]=sc.nextFloat();
		System.out.println("Estudiante 3");
		calificacion[3]=sc.nextFloat();
		System.out.println("Estudiante 4");
		calificacion[4]=sc.nextFloat();
		System.out.println("Estudiante 5");
		calificacion[5]=sc.nextFloat();
		System.out.println("Estudiante 6");
		calificacion[6]=sc.nextFloat();
		promedio=(calificacion[1]+calificacion[2]+calificacion[3]+calificacion[4]+calificacion[5]+calificacion[6])/6;
		System.out.println("El alumno 1 tuvo una calificacion de " + calificacion[1]);
		System.out.println("El alumno 2 tuvo una calificacion de " + calificacion[2]);
		System.out.println("El alumno 3 tuvo una calificacion de " + calificacion[3]);
		System.out.println("El alumno 4 tuvo una calificacion de " + calificacion[4]);
		System.out.println("El alumno 5 tuvo una calificacion de " + calificacion[5]);
		System.out.println("El alumno 6 tuvo una calificacion de " + calificacion[6]);
		System.out.println("El promedio del grupo fue de " + promedio);
	}
}