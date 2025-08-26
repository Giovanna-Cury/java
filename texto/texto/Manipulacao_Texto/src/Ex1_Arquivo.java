import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Ex1_Arquivo {
    public static void main(String[] args) {
        String nomeArquivo = "aluno.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(nomeArquivo))) {
            String linha;
            
            while ((linha = br.readLine()) != null) {
                String[] dados = linha.split(";");
                String nome = dados[0];
                double nota1 = Double.parseDouble(dados[1]);
                double nota2 = Double.parseDouble(dados[2]);
                double nota3 = Double.parseDouble(dados[3]);
                
                double media = (nota1 + nota2 + nota3) / 3;
                String situacao = media >= 6 ? "Aprovado" : "Reprovado";
                
                System.out.printf("Aluno: %s\n", nome);
                System.out.printf("Média: %.2f\n", media);
                System.out.printf("Situação: %s\n\n", situacao);
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Erro ao converter as notas para número: " + e.getMessage());
        }
    }
}
