
import java.io.*;
import java.util.*;

public class Ex2_Arquivo {
    public static void main(String[] args) {
        // Variáveis para contagem de tipos de triângulos
        int equilatero = 0;
        int isosceles = 0;
        int escaleno = 0;
        int naoTriangulo = 0;

        // Nome do arquivo de dados
        String nomeArquivo = "dados.txt";
        
        // Abrir e ler o arquivo
        try (BufferedReader br = new BufferedReader(new FileReader(nomeArquivo))) {
            String linha;
            
            // Ler cada linha do arquivo
            while ((linha = br.readLine()) != null) {
                // Quebrar a linha pelos separadores ";"
                String[] partes = linha.split(";");
                
                if (partes.length == 3) {
                    // Converter os valores para números reais
                    double a = Double.parseDouble(partes[0]);
                    double b = Double.parseDouble(partes[1]);
                    double c = Double.parseDouble(partes[2]);
                    
                    // Verificar se os lados podem formar um triângulo
                    if (a + b > c && a + c > b && b + c > a) {
                        // Classificar o tipo do triângulo
                        if (a == b && b == c) {
                            equilatero++;
                        } else if (a == b || b == c || a == c) {
                            isosceles++;
                        } else {
                            escaleno++;
                        }
                    } else {
                        naoTriangulo++;
                    }
                }
            }
            
            // Imprimir os resultados
            System.out.println("Triângulos equiláteros: " + equilatero);
            System.out.println("Triângulos isósceles: " + isosceles);
            System.out.println("Triângulos escaleno: " + escaleno);
            System.out.println("Não são triângulos: " + naoTriangulo);
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
        }
    }
}
