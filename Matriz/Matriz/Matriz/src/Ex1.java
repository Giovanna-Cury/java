import java.util.Scanner;

public class Ex1 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int[][] m = new int[4][4];
		int dp = 0, ds = 0;
		
		// entrada de dados
		for(int i = 0; i < m.length; i++) {
			for(int j = 0; j < m[i].length; j++) {
				System.out.print("valor: ");
				m[i][j] = sc.nextInt();
				
				// diagonal principal
				if(i == j) {
					dp += m[i][j];  // dp = dp + ....
				}
				
				// diagonal secundária
				if(i + j == m.length - 1) {
					ds += m[i][j];
				}
			}
		}
		
		// impressão dos dados
		for(int i = 0; i < m.length; i++) {
			for(int j = 0; j < m[i].length; j++) {
				elementSpace(m[i][j]);
				
			}
			
			pularLinha();
		}
		
		System.out.println("diagonal principal = " + dp);
		System.out.println("diagonal secundária = " + ds);
	}
	
	private static void elementSpace(int valor) {
		System.out.print(valor + "\t" );
	}

	private static void pularLinha() {
		System.out.println();
		System.out.println();
	}
}
