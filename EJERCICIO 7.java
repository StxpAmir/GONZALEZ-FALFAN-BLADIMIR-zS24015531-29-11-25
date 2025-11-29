import java.util.Scanner;
public class Ejercicio7{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		int numero,i;
		System.out.println("Numero a multiplicar");
		numero=sc.nextInt();
		System.out.println("Tabla de multiplicar del numero " + numero);
		for(i=1;i<11;i++){
			System.out.println(numero + " x " + i + " = " + (i*numero));
		}
	}
}