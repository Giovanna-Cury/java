import java.util.*;

public class Ex1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicita ao usuário o número de palavras
        System.out.println("Digite o número de palavras:");
        int n = scanner.nextInt();
        scanner.nextLine();  // Consome a quebra de linha após o número

        // Cria uma lista para armazenar as palavras
        List<String> palavras = new ArrayList<>();
        
        // Lê as palavras
        System.out.println("Digite as palavras:");
        for (int i = 0; i < n; i++) {
            String palavra = scanner.nextLine();
            palavras.add(palavra);
        }

        // Encontra e imprime os pares inversos
        System.out.println("\nPares inversos encontrados:");
        for (int i = 0; i < palavras.size(); i++) {
            for (int j = i + 1; j < palavras.size(); j++) {
                String palavra1 = palavras.get(i);
                String palavra2 = palavras.get(j);
                
                // Verifica se uma palavra é o inverso da outra
                if (isInverso(palavra1, palavra2)) {
                    System.out.println("(" + palavra1 + ", " + palavra2 + ")");
                }
            }
        }

        scanner.close();
    }

    // Método para verificar se uma palavra é o inverso da outra
    public static boolean isInverso(String palavra1, String palavra2) {
        // Inverte a primeira palavra
        StringBuilder invertida = new StringBuilder(palavra1).reverse();
        // Verifica se a palavra invertida é igual à segunda palavra
        return invertida.toString().equals(palavra2);
    }
}

