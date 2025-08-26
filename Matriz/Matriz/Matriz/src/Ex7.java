import java.util.Random;

public class Ex7 {
	public static void main(String[] args) {
		
		Random rd = new Random();
		int ordem = rd.nextInt(2, 8);
		int[][] x = new int[ordem][ordem];
		int aux, tamanho;		
		
		// preencher e imprimir a matriz
		for(int i = 0; i < ordem; i++) {
			for(int j = 0; j < ordem; j++) {
				x[i][j] = rd.nextInt(20);
				System.out.print(x[i][j] + "\t");
			}
			System.out.println();
		}
		
		// troca das diagonais
		tamanho = ordem - 1;
		for(int i = 0; i < ordem; i++) {
			aux = x[i][i];
			x[i][i] = x[i][tamanho];
			x[i][tamanho] = aux;
			tamanho--;
		}
		
		// impressão da matriz após a troca das diagonais
		System.out.println();
		for(int i = 0; i < ordem; i++) {
			for(int j = 0; j < ordem; j++) {
				System.out.print(x[i][j] + "\t");
			}
			System.out.println();
		}
		
		
	}
}
