import java.util.Random;
import java.util.Scanner;

public class ex6 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Random aleatorio = new Random();

        int maxEquipes = 0;
        int aux = 0, aux2 = 0, aux3 = 0, aux4 = 0, aux5 = 0;

        System.out.println("Digite o número de equipes participantes: ");
        maxEquipes = entrada.nextInt();

        int valor[] = new int[maxEquipes];
        int equipes[] = new int[maxEquipes];
        int notas[] = new int[maxEquipes];
        int pontuacao[] = new int[maxEquipes];
        int pontuacao2[] = new int[maxEquipes];

        for (int i = 0; i < maxEquipes; i++) {
            System.out.println("Digite o número da " + (i + 1) + "a equipe: ");
            equipes[i] = entrada.nextInt();
            notas[i] = aleatorio.nextInt(10) + 1;
        }

       for (int i = 0; i < maxEquipes; i++) {
            System.out.println("Nota da equipe " + equipes[i] + ": " + notas[i]);
       }

        System.out.println("----------CONFRONTOS-------------");

        for (int i = 0; i < maxEquipes; i++) {
            valor[i] = aleatorio.nextInt(10) + 1;

            for (int j = i + 1; j < maxEquipes; j++) {

                valor[j] = aleatorio.nextInt(10) + 1;
                System.out.println("Confronto " + (aux3 + 1));
                System.out.println("Valor equipe " + equipes[i] + ": " + valor[i]);
                System.out.println("Valor equipe " + equipes[j] + ": " + valor[j]);
                System.out.println("");
                aux3++;

                if (valor[i] > valor[j]) {
                    pontuacao[i]++;
                    System.out.println("Ponto para equipe " + equipes[i]);
                    System.out.println("");

                } else if (valor[j] > valor[i]) {
                    pontuacao[j]++;
                    System.out.println("Ponto para equipe " + equipes[j]);
                    System.out.println("");

                } else if (valor[i] == valor[j]) {

                    if (notas[i] >= notas[j]) {
                        pontuacao[i]++;
                        System.out.println("Nota do design do robô da equipe " + equipes[i] + ": " + notas[i]);
                        System.out.println("Nota do design do robô da equipe " + equipes[j] + ": " + notas[j]);
                        System.out.println("");
                        System.out.println("Ponto para equipe " + equipes[i]);
                        System.out.println("");
                    } else if (notas[j] > notas[i]) {
                        pontuacao[j]++;
                        System.out.println("Nota do design do robô da equipe " + equipes[i] + ": " + notas[i]);
                        System.out.println("Nota do design do robô da equipe " + equipes[j] + ": " + notas[j]);
                        System.out.println("Ponto para equipe " + equipes[j]);
                        System.out.println("");
                    }
                }
            }
        }

        System.out.println("------------CLASSIFICAÇAO--------------- ");

        for (int i = 0; i < maxEquipes; i++) {
            for (int j = (i + 1); j < maxEquipes; j++) {
                if (pontuacao[j] > pontuacao[i]) {
                    aux = equipes[j];
                    equipes[j] = equipes[i];
                    equipes[i] = aux;
                    aux2 = pontuacao[j];
                    pontuacao[j] = pontuacao[i];
                    pontuacao[i] = aux2;
                    aux5 = notas[j];
                    notas[j] = notas[i];
                    notas[i] = aux5;
                }else if (pontuacao[i] == pontuacao[j]) {
                    if (notas[j] > notas[i]) {
                        aux = equipes[j];
                        equipes[j] = equipes[i];
                        equipes[i] = aux;
                        aux2 = pontuacao[j];
                        pontuacao[j] = pontuacao[i];
                        pontuacao[i] = aux2;
                        aux5 = notas[j];
                        notas[j] = notas[i];
                        notas[i] = aux5;
                    } else if(notas[j] == notas[i]){
                        aux = equipes[i];
                        equipes[i] = equipes[j];
                        equipes[j] = aux;
                        aux2 = pontuacao[i];
                        pontuacao[i] = pontuacao[j];
                        pontuacao[j] = aux2;
                        aux5 = notas[i];
                        notas[i] = notas[j];
                        notas[j] = aux5;
                    }
                }
            }
        }

        System.out.println("AS TRÊS MELHORES EQUIPES SÃO: ");
        System.out.println("");

        for (int i = 0; i < 3; i++) {
            System.out.println("Equipe número " + equipes[i]);
            System.out.println("Pontuaçao: " + pontuacao[i]);
            System.out.println("Nota design robô: " + notas[i]);
            System.out.println("");
        }

        System.out.println("------------FINAIS-------------");

        for (int i = 0; i < 3; i++) {
            valor[i] = aleatorio.nextInt(10) + 1;
            for (int j = i + 1; j < 3; j++) {
                valor[j] = aleatorio.nextInt(10) + 1;
                System.out.println("Confronto " + (aux4 + 1));
                System.out.println("Valor equipe " + equipes[i] + ": " + valor[i]);
                System.out.println("Valor equipe " + equipes[j] + ": " + valor[j]);
                System.out.println("");
                aux4++;
                if (valor[i] > valor[j]) {
                    pontuacao2[i] = pontuacao2[i] + 2;
                    System.out.println("2 pontos para equipe " + equipes[i]);
                    System.out.println("");
                } else if (valor[j] > valor[i]) {
                    pontuacao2[j] = pontuacao2[j] + 2;
                    System.out.println("2 pontos para equipe " + equipes[j]);
                    System.out.println("");
                } else if (valor[i] == valor[j]) {
                    if (notas[i] > notas[j]) {
                        pontuacao2[i]++;
                        System.out.println("Nota do design do robô da equipe " + equipes[i] + ": " + notas[i]);
                        System.out.println("Nota do design do robô da equipe " + equipes[j] + ": " + notas[j]);
                        System.out.println("1 ponto para equipe " + equipes[i]);
                        System.out.println("");
                    } else if (notas[j] > notas[i]) {
                        pontuacao2[j]++;
                        System.out.println("Nota do design do robô da equipe " + equipes[j] + ": " + notas[j]);
                        System.out.println("Nota do design do robô da equipe " + equipes[i] + ": " + notas[i]);
                        System.out.println("1 ponto para equipe " + equipes[j]);
                        System.out.println("");
                    }
                }
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = (i + 1); j < 3; j++) {
                if (pontuacao2[j] > pontuacao2[i]) {
                    aux = equipes[j];
                    equipes[j] = equipes[i];
                    equipes[i] = aux;
                    aux2 = pontuacao2[j];
                    pontuacao2[j] = pontuacao2[i];
                    pontuacao2[i] = aux2;
                    aux5 = notas[j];
                    notas[j] = notas[i];
                    notas[i] = aux5;
                } else if (pontuacao2[i] == pontuacao2[j]) {
                    if (notas[j] > notas[i]) {
                        aux = equipes[j];
                        equipes[j] = equipes[i];
                        equipes[i] = aux;
                        aux2 = pontuacao2[j];
                        pontuacao2[j] = pontuacao2[i];
                        pontuacao2[i] = aux2;
                        aux5 = notas[j];
                        notas[j] = notas[i];
                        notas[i] = aux5;
                    } else if (notas[j] == notas[i]) {
                        aux = equipes[i];
                        equipes[i] = equipes[j];
                        equipes[j] = aux;
                        aux2 = pontuacao[i];
                        pontuacao[i] = pontuacao[j];
                        pontuacao[j] = aux2;
                        aux5 = notas[i];
                        notas[i] = notas[j];
                        notas[j] = aux5;
                    }
                }
            }
        }

        System.out.println("---------EQUIPE VENCEDORA-----------");
        System.out.println("Equipe número " + equipes[0]);
        System.out.println("Pontuaçao: " + pontuacao2[0]);
        System.out.println("Nota design robô: " + notas[0]);
        System.out.println("");
    }
}
