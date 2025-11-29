import java.util.Scanner;
public class Ejercicio3{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		int elegir;
		int pago=0;
		char otro='s';
		do{
			System.out.println("CAJERO AUTOMATICO");
			System.out.println("   1.-Consulta");
			System.out.println("   2.-Pago del mes");
			System.out.println("   3.-Pago del adeudo");
			System.out.println("   4.-Salir");
			elegir=sc.nextInt();
			
			switch(elegir){
					case 1:
						System.out.println("SECCION DE CONSULTA");
						System.out.println();
						System.out.println("Tienes un adeudo de $1,000");
				break;
				case 2:
					int adeudo=1000;
					System.out.println("SECCION DE PAGO DEL MES");
					System.out.println("Pago del mes : $" +adeudo);
					System.out.println("Coloque la cantidad a pagar");
					pago=sc.nextInt();
				
					if(pago<adeudo)
						System.out.println("Todavia debe dinero");
					else
						System.out.println("Pago realizado exitosamente");
				break;
				case 3:
					System.out.println("SECCION DE PAGO DE ADEUDO");
					System.out.println("Tiene un adeudo de $1000");
					System.out.print("Su deposito sera de : $");
					pago=sc.nextInt();
					if(pago<1000)
						System.out.println("Todavia debe dinero");
					else
						System.out.println("Pago realizado exitosamente");
				break;
				case 4:
					System.out.println("Hasta luego");
					System.exit(0);
				break;
				default:
					System.out.println("Opcion no valida");
				break;
			}
			System.out.println("¿Desea consultar otro servicio?(s/n)");
			otro=sc.next().charAt(0);
		}while(otro=='s'||otro=='S');
		System.out.println("Hasta luego");
	}
}