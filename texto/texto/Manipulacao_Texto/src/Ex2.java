public class Ex2 {

	public static String rotacionar(String texto, int deslocamento) {
        StringBuilder resultado = new StringBuilder();

        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);

            if (Character.isUpperCase(c)) {
                c = (char) ('A' + (c - 'A' + deslocamento) % 26);
            }
            else if (Character.isLowerCase(c)) {
                c = (char) ('a' + (c - 'a' + deslocamento) % 26);
            }

            resultado.append(c);
        }

        return resultado.toString();
    }

    public static void main(String[] args) {
        String texto = "HAL";
        int deslocamento = -1;
        String textoRotacionado = rotacionar(texto, deslocamento);
        System.out.println("Texto original: " + texto);
        System.out.println("Texto rotacionado: " + textoRotacionado);

    
    }
}

