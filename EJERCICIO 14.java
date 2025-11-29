import java.util.Scanner;
public class Ejercicio14{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		String[] nombre=new String[4];
		int [][] sueldo=new int[4][3];
		int[] totales=new int[4];
		System.out.println("Introduce 4 nombres");
		for(int i=0;i<4;i++){
			System.out.println("Nombre del empleado " + (i+1));
			nombre[i]=sc.nextLine();
		}
		for(int i =0;i<4;i++){
			System.out.println("Ingresos de " + nombre[i] );
			for(int j=0;j<3;j++){
				System.out.println("Mes " + (i+1));
				sueldo[i][j]=sc.nextInt();
				totales[i]+=sueldo[i][j];
			}
		}

		System.out.println("----------------------------------------------");
		System.out.println("Empleado              Mes1      Mes2     Mes3      Total");
		System.out.println("----------------------------------------------");
		for(int i=0;i<4;i++){
			System.out.printf("%-15s %8d %10d %10d %10d\n",
				nombre[i],sueldo[i][0], sueldo[i][1], sueldo[i][2], totales[i]);
		}
	sc.close();
	}
}	