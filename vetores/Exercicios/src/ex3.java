import java.util.Scanner;

public class ex3 {

	public static void main(String[] args) {
			
Scanner sc = new Scanner(System.in);
		
		double[] media = new double[4];
		double nota1, nota2, nota3, nota4;
		int totalAlunosAprovados = 0;
		
		for(int i = 0; i < media.length; i++) {
			System.out.println("----------- Aluno " + (i + 1) + " -------------");
			System.out.print("Nota 1: ");
			nota1 = sc.nextDouble();
			System.out.print("Nota 2: ");
			nota2 = sc.nextDouble();
			System.out.print("Nota 3: ");
			nota3 = sc.nextDouble();
			System.out.print("Nota 4: ");
			nota4 = sc.nextDouble();
			media[i] = (nota1 + nota2 + nota3 + nota4) / 4;
			if(media[i] >= 6) {
				totalAlunosAprovados++;
			}
		}
		System.out.println("total de alunos aprovados = " + totalAlunosAprovados);

	}

}
