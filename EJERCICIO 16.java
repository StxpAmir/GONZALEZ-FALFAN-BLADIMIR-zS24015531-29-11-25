import java.util.Scanner;
public class Ejercicio16{
	public static void main(String args[]){
	Scanner sc= new Scanner(System.in);
		String[][] tienda=new String[3][3];
		String[] Titulos={"Articulo","Talla","Color"};
		System.out.println("Coloca 3 articulos ");
		for(int i=0;i<3;i++){
			System.out.println("\nArticulo #" + (i+1));
			System.out.print(" Nombre (camisa,zapato,pantalon)");
			tienda[i][0]=sc.nextLine();
			System.out.print(" Talla : ");
			tienda[i][1]=sc.nextLine();
			System.out.print(" Color : ");
			tienda[i][2]=sc.nextLine();
		}
		System.out.printf("%.12s %-8s %-10s\n",Titulos[0],Titulos[1],Titulos[2]);
		for(int i=0;i<3;i++){
			System.out.printf("%-12s %-8s %-10s\n", tienda[i][0], tienda[i][1], tienda[i][2]);
		}
	sc.close();
	}
}