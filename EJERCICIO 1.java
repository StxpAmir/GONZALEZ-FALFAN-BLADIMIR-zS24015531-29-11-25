import java.util.Scanner;
public class Ejercicio1{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		int i=0;
		String Nombre1="",Nombre2="",Nombre3="",Nombre4="",Nombre5="",Nombre6="",Nombre7="",Nombre8="",Nombre9="",Nombre10="";
		System.out.println(" Coloca los nombres ");
		do{
			System.out.println("Nombre numero " + (i+1));
			Nombre1=sc.nextLine();
			System.out.println("Nombre numero " + (i+2));
			Nombre2=sc.nextLine();
			System.out.println("Nombre numero " + (i+3));
			Nombre3=sc.nextLine();
			System.out.println("Nombre numero " + (i+4));
			Nombre4=sc.nextLine();
			System.out.println("Nombre numero " + (i+5));
			Nombre5=sc.nextLine();
			System.out.println("Nombre numero " + (i+6));
			Nombre6=sc.nextLine();
			System.out.println("Nombre numero " + (i+7));
			Nombre7=sc.nextLine();
			System.out.println("Nombre numero " + (i+8));
			Nombre8=sc.nextLine();
			System.out.println("Nombre numero " + (i+9));
			Nombre9=sc.nextLine();
			System.out.println("Nombre numero " + (i+10));
			Nombre10=sc.nextLine();
		}while(i==10);
		System.out.println("Todos los nombres a continuacion");
		System.out.println(Nombre1);
		System.out.println(Nombre2);
		System.out.println(Nombre3);
		System.out.println(Nombre4);
		System.out.println(Nombre5);
		System.out.println(Nombre6);
		System.out.println(Nombre7);
		System.out.println(Nombre8);
		System.out.println(Nombre9);
		System.out.println(Nombre10);
	sc.close();
	}
}