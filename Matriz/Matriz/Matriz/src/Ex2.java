import java.util.Random;

public class Ex2 {
	public static void main(String[] args) {
		
		Random rd = new Random();
		int[][] m = new int[4][4];
		int maior = 0;
		
		for(int i = 0; i < m.length; i++) {
			for(int j = 0; j < m[i].length; j++) {
				m[i][j] = rd.nextInt(25);
				System.out.print(m[i][j] + "\t");
				if(m[i][j] > maior) {
					maior = m[i][j];
				}
			}
			System.out.println();
		}
		System.out.println("maior = " + maior);
		
		// impressão da localização
		System.out.println("Posição Java:");
		for(int i = 0; i < m.length; i++) {
			for(int j = 0; j < m[i].length; j++) {
				if(m[i][j] == maior) {
					System.out.println("(" + i + ", " + j + ")");
				}
			}
		}
		
		
		// impressão da localização
		System.out.println("Posição Cartesiano:");
		for(int i = 0; i < m.length; i++) {
			for(int j = 0; j < m[i].length; j++) {
				if(m[i][j] == maior) {
					int pos_i=i+1;
					int pos_j=j+1;
					System.out.println("(" +pos_i + ", " + pos_j + ")");
				}
			}
		}
	}
}
