import java.util.Scanner;
public class Ejercicio17{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		System.out.println("Cuantos atletas vas a registrar");
		int n=sc.nextInt();
		String[] nombre=new String[n];
		String[] apellido=new String[n];
		String[] especialidad=new String[n];
		double[] tiempo=new double[n];
		System.out.println("Registro de " + n + " atletas");
		for(int i=0;i<n;i++){
			System.out.print("Nombre " + (i+1) + " : ");
			nombre[i]=sc.next();
			System.out.print("Apellido " + (i+1) + " : ");
			apellido[i]=sc.next();
			System.out.print("Especialidad " + (i+1) + " : ");
			especialidad[i]=sc.next();
			System.out.print("Tiempo : ");
			tiempo[i]=sc.nextDouble();
			System.out.println("");
		}
		System.out.println("\nNombre      Apellido      Especialidad      Tiempo");
		for(int i=0;i<n;i++){
			System.out.printf("%-12s %-13s %-16s %2f\n",
				nombre[i], apellido[i], especialidad[i], tiempo[i]);
		}
	sc.close();
	}
}
			
			