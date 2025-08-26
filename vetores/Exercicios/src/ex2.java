import java.util.Scanner;

public class ex2 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		int [] y = new int [5];
		int impar = 0;
		
		for (int i = 0; i < y.length; i++) {
			System.out.println("Valor");
			y [i] = sc.nextInt();
			if (y[i] % 2 !=0){
				impar++;
			}
		}
		
		System.out.println("A quantidade de numero impar é: " + impar);
		System.out.println("A quantidade de numero par é: " + (y.length - impar));
		
		
		
		
		
		
		
		
		
		
	}

}
