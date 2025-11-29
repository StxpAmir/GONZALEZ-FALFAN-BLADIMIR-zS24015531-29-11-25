import java.util.Scanner;
public class Ejercicio15{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
		String [] pais = new String[4];
		double[][] temp=new double[4][3];
		double[] media=new double[4];
		System.out.println("Pon 4 paises");
		int i =0;
		while(i<4){
			System.out.println("Pais " + (i+1) + " :  ");
			pais[i] = sc.nextLine();
			i++;
		}
		i=0;
		while(i<4){
			System.out.println("Temperatura para " + pais[i]);
			int j=0;
			double suma = 0;
			while(j<3){
				System.out.println("  Mes  " + (j+1));
				temp[i][j]=sc.nextDouble();
				suma+=temp[i][j];
				j++;
			}
			media[i]=suma/3.0;
			i++;
		}
		System.out.println("Resultados");
		int k=0;
		int max=0;
		while(k<4){
			System.out.print(pais[k] + "    Temperaturas:   ");
			int m=0;
			while(m<3){
				System.out.print(temp[k][m] + "  ");
				m++;
			}
			System.out.printf("  |Media %.2f\n", media[k]);
			if(media[k]>media[max]) max=k;
			k++;
		}
	sc.close();
	}
}			