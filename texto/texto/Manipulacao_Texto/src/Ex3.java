import java.util.*;

public class Ex3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        List<String> palavras = Arrays.asList("JAVA", "DESENVOLVIMENTO", "PROGRAMACAO", "COMPUTADOR", "JOGO");
        
        String palavraEscolhida = palavras.get(random.nextInt(palavras.size()));
        StringBuilder palavraOculta = new StringBuilder("_".repeat(palavraEscolhida.length()));
        
        int tentativasErradas = 0;
        Set<Character> letrasErradas = new HashSet<>();
        Set<Character> letrasCorretas = new HashSet<>();
        
        while (tentativasErradas < 6) {
            System.out.println("Palavra: " + palavraOculta);
            System.out.println("Letras erradas: " + letrasErradas);
            System.out.print("Digite uma letra: ");
            char letra = scanner.next().toUpperCase().charAt(0);
            
            if (letrasErradas.contains(letra) || letrasCorretas.contains(letra)) {
                System.out.println("Você já tentou essa letra. Tente outra.");
                continue;
            }
            
            if (palavraEscolhida.indexOf(letra) >= 0) {
                for (int i = 0; i < palavraEscolhida.length(); i++) {
                    if (palavraEscolhida.charAt(i) == letra) {
                        palavraOculta.setCharAt(i, letra);
                    }
                }
                letrasCorretas.add(letra);
            } else {
                tentativasErradas++;
                letrasErradas.add(letra);
                System.out.println("-> Você errou pela " + tentativasErradas + "ª vez. Tente de novo!");
            }
            
            if (palavraOculta.toString().equals(palavraEscolhida)) {
                System.out.println("Parabéns! Você acertou a palavra: " + palavraEscolhida);
                break;
            }
        }
        
        if (tentativasErradas == 6) {
            System.out.println("Você perdeu! A palavra era: " + palavraEscolhida);
        }
        
        scanner.close();
    }
}

