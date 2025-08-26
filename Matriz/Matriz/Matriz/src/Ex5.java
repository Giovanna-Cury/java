import java.util.Random;
import java.util.Scanner;

public class Ex5 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Random rd = new Random();
		int linha, coluna;
		
		System.out.print("Total de linhas: ");
		linha = sc.nextInt();
		System.out.print("Total de colunas: ");
		coluna = sc.nextInt();
		
		int[][] c = new int[linha][coluna];
		int[][] ct = new int[coluna][linha];
		
		for(int i = 0; i < linha; i++) {
			for(int j = 0; j < coluna; j++) {
				c[i][j] = rd.nextInt(20);
				ct[j][i] = c[i][j];
				System.out.print(c[i][j] + "\t");
 			}
			System.out.println();
		}
		
		System.out.println();
		for(int i = 0; i < coluna; i++) {
			for(int j = 0; j < linha; j++) {
				System.out.print(ct[i][j] + "\t");
			}
			System.out.println();
		}
	}
}
