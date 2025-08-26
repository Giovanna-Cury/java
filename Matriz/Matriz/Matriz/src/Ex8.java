import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Ex8 {
    public static void main(String[] args) {
        String[] emails = {
            "exemplo@dominio.com",  // válido
            "@dominio.com",         // inválido
            "exemplo@dominio@",      // inválido
            "exemplo@dominio.c@om",  // inválido
            "exemplo@dominio.com.br" // válido
        };

        for (String email : emails) {
            // Chama a função para verificar a validade do e-mail
            boolean valido = verificarEmail(email);
            System.out.println(email + " " + valido);
        }
    }

    // Função que verifica se o e-mail é válido
    public static boolean verificarEmail(String email) {
        // Verificar se o @ está no começo ou no final
        if (email.startsWith("@") || email.endsWith("@")) {
            return false;
        }

        // Usando expressão regular para validar o formato básico de e-mail
        String regex = "^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(email);

        // Verifica se a expressão regular bate com o e-mail
        return matcher.matches();
    }
}

