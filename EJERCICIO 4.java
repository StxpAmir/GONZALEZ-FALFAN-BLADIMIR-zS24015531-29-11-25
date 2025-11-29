import java.util.Scanner;
public class Ejercicio4{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		char repetir='s';
		double saldo=5000;
		double retiro=0;
		do{
			System.out.println("CAJERO AUTOMATICO");
			System.out.println("Tiene un saldo de $ " + saldo);
			System.out.println("¿Cual es la cantidad que quiere retirar?");
			System.out.print("Retirar $");
			retiro=sc.nextDouble();
			if(retiro>saldo)
			{
				System.out.println("Retiro fallido, no tiene posee esa cantidad de dinero en el banco");
			}
			if(retiro<saldo)
			{
				System.out.println("Retiro un total de $" + retiro);
				saldo-=retiro;
			}
			
			System.out.println("Desea retirar otra cantidad de dinero?");
			repetir=sc.next().charAt(0);
			System.out.println("Le queda un total de $" + saldo);
		}while(repetir=='s'||repetir=='S');
	}
}
			