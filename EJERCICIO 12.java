import java.util.Scanner;
public class Ejercicio12{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		int dia[]={1,2,3,4,5,6,7},mayor=0;
		double venta[];
		double total=0;
		venta= new double[7];
		for (int i=0;i<=6;i++){
			System.out.println("Cuanto gano en el dia " + dia[i]);
			venta[i]=sc.nextDouble();
			total+=venta[i];
			if(venta[i]>venta[mayor])
				mayor=i;
			
		}
		System.out.println("El dia con mayor ganancia fue el dia " + dia[mayor] + " con una ganancia de " + venta[mayor]);
		System.out.println("El total fue de " + total);
	}
}