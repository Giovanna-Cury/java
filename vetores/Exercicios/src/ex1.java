import java.util.Scanner;

public class ex1 {

	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		int [] x = new int [5];
		int maior = Integer.MIN_VALUE;
		int menor = Integer.MAX_VALUE;
		
		for (int i = 0; i < x.length; i++) {
			System.out.println("Valor:");
			x [i] = sc.nextInt();
			if (x [i] > maior) {
				maior = x[i];
			}
			if ( x[i] < menor) {
				menor = x[i];
			}
		}
		
		System.out.println("Maior valor é: " + maior);
		System.out.println("Menor valor é: " +menor);
		
		 
	}

}
