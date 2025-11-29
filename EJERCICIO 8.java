public class Ejercicio8{
	public static void main(String args[]){
		int i,dinero=500;
		double dinerointeres=500;
		for(i=0;i<11;i++){
			dinero+=500;
		}
		System.out.println("Durante cada mes se ahorro un total de $500");
		System.out.println("Al final del año se ahorro un total de " + dinero);
		for(i=0;i<11;i++){
			dinerointeres+=500;
			dinerointeres=dinerointeres+(dinerointeres*0.09);
		}
		System.out.println("Cada año se sumaba un 9% de interes");
		System.out.print("Con el interes aplicado el total ahorrado fue de $" + dinerointeres);
	}
}