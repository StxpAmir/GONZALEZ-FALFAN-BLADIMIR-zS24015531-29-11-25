import java.util.Scanner;
public class Ejercicio6{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		int i,TotalReprobados=0,TotalAprobados=0;
		float calificacion,calificacionpromedio=0,promedio=0;
		for(i=0;i<=4;i++){
			System.out.println("Alumno " + (i+1));
			System.out.print("Calificacion: ");
			calificacion=sc.nextFloat();
			if(calificacion<6)
				TotalReprobados++;
			else
				TotalAprobados++;
			calificacionpromedio+=calificacion;
		}
		System.out.println("Los alumnos que aprobaron fueron " + TotalAprobados);
		System.out.println("Los alumnos que reprobaron fueron " + TotalReprobados);
		promedio=calificacionpromedio/5;
		System.out.println("El promedio de calificaciones fue de " + promedio);
	}
}
		