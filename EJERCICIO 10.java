import java.util.Scanner;
public class Ejercicio10{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		int numero[];
		numero = new int[11];
		System.out.println("Coloque diez numeros");
		System.out.print("Primer numero = ");
		numero[1]=sc.nextInt();
		System.out.print("Segundo numero = ");
		numero[2]=sc.nextInt();
		System.out.print("Tercer numero = ");
		numero[3]=sc.nextInt();
		System.out.print("Cuarto numero = ");
		numero[4]=sc.nextInt();
		System.out.print("Quinto numero = ");
		numero[5]=sc.nextInt();
		System.out.print("Sexto numero = ");
		numero[6]=sc.nextInt();
		System.out.print("Septimo numero = ");
		numero[7]=sc.nextInt();
		System.out.print("Octavo numero = ");
		numero[8]=sc.nextInt();
		System.out.print("Noveno numero = ");
		numero[9]=sc.nextInt();
		System.out.print("Decimo numero = ");
		numero[10]=sc.nextInt();
		System.out.println("");
		System.out.println("NUMEROS INVERTIDO");
		System.out.println(numero[10]);
		System.out.println(numero[9]);
		System.out.println(numero[8]);
		System.out.println(numero[7]);
		System.out.println(numero[6]);
		System.out.println(numero[5]);
		System.out.println(numero[4]);
		System.out.println(numero[3]);
		System.out.println(numero[2]);
		System.out.println(numero[1]);
	}
}