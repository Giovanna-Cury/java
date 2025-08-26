import java.util.Random;

public class ex7 {

	public static void main(String[] args) {
		
		Random rd = new Random();
		int[] v = new int [10];
		boolean temrepetido;
		
		for (int i = 0; i < v.length; i++) {
			v[i] = rd.nextInt(100);
			temrepetido = false;
			for (int j = 0; j < v.length; j++) {
				if(v[i] == v[j]) {
					temrepetido = true;
					break;
				}
			}
			
			if(!temrepetido) {
				System.out.println(v[i] + "  ");
				i++;
			}
		}
		
		
	}

}
