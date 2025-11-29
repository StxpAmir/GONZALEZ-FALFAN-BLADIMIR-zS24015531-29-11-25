import java.util.Scanner;
public class Ejercicio11{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		int numero[], buscar;
		numero = new int[8];
		System.out.println("Ingrese 8 numeros");
		System.out.print("1.-  ");
		numero[0]=sc.nextInt();
		System.out.print("2.-  ");
		numero[1]=sc.nextInt();
		System.out.print("3.-  ");
		numero[2]=sc.nextInt();
		System.out.print("4.-  ");
		numero[3]=sc.nextInt();
		System.out.print("5.-  ");
		numero[4]=sc.nextInt();
		System.out.print("6.-  ");
		numero[5]=sc.nextInt();
		System.out.print("7.-  ");
		numero[6]=sc.nextInt();
		System.out.print("8.-  ");
		numero[7]=sc.nextInt();
		System.out.println("Que numero quieres buscar?");
		buscar=sc.nextInt();
		if(buscar==numero[0]||buscar==numero[1]||buscar==numero[2]||buscar==numero[3]||buscar==numero[4]||buscar==numero[5]||buscar==numero[6]||buscar==numero[7])
			System.out.println("Si existe el numero " + buscar + " en el arreglo");
		else
			System.out.println("No esta el numero " + buscar);
	}
}