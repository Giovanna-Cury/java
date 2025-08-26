import java.text.DecimalFormat;
import java.util.Random;

public class Ex3 {
	public static void main(String[] args) {
		
		DecimalFormat mascara = new DecimalFormat("#,##0.00");
		Random rd = new Random();
		double[][] temperatura = new double[3][3];
		double media = 0d;
		double maior_media = 0d;
		int maior_ano_media = 0;
		
		for(int ano = 0; ano < temperatura.length; ano++) {
			for(int mes = 0; mes < temperatura[ano].length; mes++) {
				temperatura[ano][mes] = rd.nextDouble(5, 36);
				System.out.print(mascara.format(temperatura[ano][mes]) + "\t");
				media+=temperatura[ano][mes];
			}
			media=media/temperatura.length ;
			if (media>maior_media){
				maior_media=media;
				maior_ano_media = ano;
			}
			System.out.println();
			System.out.println("Media:" + media + " / Ano:" + ano);
			System.out.println();
			media = 0d;

		}
		
		System.out.println("A maior media foi:" + maior_media);
		System.out.println("O ano da maior media foi: " + maior_ano_media);
	}
}
