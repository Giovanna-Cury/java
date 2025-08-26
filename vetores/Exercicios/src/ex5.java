import java.util.Scanner;
public class ex5 {

	public static void main(String[] args) {

		Scanner in = new Scanner(System.in);
		int tamanho;
		System.out.print("Qual o total de números? ");
		tamanho = in.nextInt();
		int[] v = new int[tamanho];
		boolean isArrayEspecial = true;
		
		// entrada de dados
		for (int i = 0; i < v.length; i++) {
			System.out.print("Valor: ");
			v[i] = in.nextInt();
		}
		
		// verificando se o array é especial
		if(tamanho != 1) {
			for(int i = 0; i < v.length - 1; i++) {
				if(v[i] % 2 == v[i + 1] % 2) {
					isArrayEspecial = false;
					break;
				}
			}
		}
		if(isArrayEspecial) {
			System.out.println("Vetor especial");
		}
		else {
			System.out.println("Vetor não especial");
		}

		}
	}


