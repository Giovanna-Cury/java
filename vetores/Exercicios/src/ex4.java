import java.util.Scanner;

public class ex4 {

	public static void main(String[] args) {

		Scanner in = new Scanner(System.in);
		int[] v = new int[5];
		int aux;
		
		// entrada de dados
		for (int i = 0; i < v.length; i++) {
			System.out.print("valor " + (i + 1) + " ");
			v[i] = in.nextInt();
		}
		
		// inversão dos valores
		for (int i = 0; i < v.length / 2; i++) {
			aux = v[i];
			v[i] = v[v.length - 1 - i];
			v[v.length - 1 - i] = aux;
		}
		
		// impressão dos elementos após a inversão
		for (int i = 0; i < v.length; i++) {
			System.out.print(v[i] + "  ");
		}	}

}
