package primeiroProjeto;

import java.util.Scanner;

public class ComandosV2 {

    public static void main(String args[]) throws InterruptedException {
        System.out.println("*****************************************************");
        System.out.println("******* PARA FINALIZAR DIGITE SAIR NO COMANDO *******");
        System.out.println("*****************************************************");
        System.out.println();

        Scanner sc = new Scanner(System.in);
        String comando = "";
        int comandos = 1;
        int qtdePassos = 0;
        int passosDados = 0;
        int bateria = 100;
        int cargaPorPasso = 2;

        while (comandos <= 5) {

            boolean andou = false;

            System.out.print("COMANDO (FRENTE, DIREITA, ESQUERDA, TRÁS): ");
            comando = sc.next();
            comando = comando.toUpperCase();
            
            if (!comando.equals("FRENTE")&&!comando.equals("TRÁS")&&!comando.equals("DIREITA")&&!comando.equals("ESQUERDA")) {
                System.out.println("COMANDO INVÁLIDO");
                System.out.println("CARGA DA BATERIA: " + bateria + "%");
            	continue;
            }
            
            System.out.print("QUANTIDADE DE PASSOS: ");
            qtdePassos = sc.nextInt();

            if (comandos == 1 && comando.equals("FRENTE"))  {
                passosDados += qtdePassos;
                bateria -=qtdePassos*cargaPorPasso;
                if(passosDados<=2){
                    andou = true;
                    System.out.println("ANDANDO PARA " + comando + " " + qtdePassos + " PASSOS. ANDOU ATÉ O MOMENTO: " +passosDados);
                    System.out.println("CARGA DA BATERIA: " + bateria + "%");
                    System.out.println();
                    if(passosDados == 2) {
                        System.out.println("TOTAL ANDANDO PARA " + comando + " " + passosDados + " PASSOS");
                        System.out.println();
                        comandos += 1;
                        passosDados = 0;
                    }
                } else {
                    passosDados -= qtdePassos;
                    bateria -=qtdePassos*cargaPorPasso;
                }
            }

            if (comandos == 2 && comando.equals("DIREITA")) {
                passosDados += qtdePassos;
                bateria -=qtdePassos*cargaPorPasso;
                if(passosDados<=3){
                    andou = true;
                    System.out.println("ANDANDO PARA " + comando + " " + qtdePassos + " PASSOS. ANDOU ATÉ O MOMENTO: " +passosDados);
                    System.out.println("CARGA DA BATERIA: " + bateria + "%");
                    System.out.println();
                    qtdePassos=0;
                    if(passosDados == 3) {
                        System.out.println("TOTAL ANDANDO PARA " + comando + " " + passosDados + " PASSOS");
                        System.out.println();
                        comandos += 1;
                        passosDados = 0;
                    }
                } else {
                    passosDados -= qtdePassos;
                    bateria -=qtdePassos*cargaPorPasso;
                }
            }

            if (comandos == 3 && comando.equals("ESQUERDA")){
                passosDados += qtdePassos;
                bateria -=qtdePassos*cargaPorPasso;
                if(passosDados<=3 ){
                    andou = true;
                    System.out.println("ANDANDO PARA " + comando + " " + qtdePassos + " PASSOS. ANDOU ATÉ O MOMENTO: " +passosDados);
                    System.out.println("CARGA DA BATERIA: " + bateria + "%");
                    System.out.println();
                    qtdePassos=0;
                    if(passosDados == 3) {
                        System.out.println("TOTAL ANDANDO PARA " + comando + " " + passosDados + " PASSOS");
                        System.out.println();
                        comandos += 1;
                        passosDados = 0;
                    }
                } else {
                    passosDados -= qtdePassos;
                    bateria -=qtdePassos*cargaPorPasso;
                }
            }

            if (comandos == 4 && comando.equals("DIREITA")) {
                passosDados += qtdePassos;
                bateria -=qtdePassos*cargaPorPasso;
                if(passosDados<=2){
                    andou = true;
                    bateria -=qtdePassos;
                    System.out.println("ANDANDO PARA " + comando + " " + qtdePassos + " PASSOS. ANDOU ATÉ O MOMENTO: " +passosDados);
                    System.out.println("CARGA DA BATERIA: " + bateria + "%");
                    System.out.println();
                    qtdePassos=0;
                    if(passosDados == 2) {
                        System.out.println("TOTAL ANDANDO PARA " + comando + " " + passosDados + " PASSOS");
                        System.out.println();
                        comandos += 1;
                        passosDados = 0;
                    }
                } else {
                    passosDados -= qtdePassos;
                    bateria -=qtdePassos*cargaPorPasso;
                }
            }

            if (comandos == 5 && comando.equals("ESQUERDA")) {
                passosDados += qtdePassos;
                bateria -=qtdePassos*cargaPorPasso;
                if(passosDados<=4){
                    andou = true;
                    bateria -=qtdePassos;
                    System.out.println("ANDANDO PARA " + comando + " " + qtdePassos + " PASSOS");
                    System.out.println();
                    qtdePassos=0;
                    if(passosDados == 4) {
                        System.out.println("ANDANDO PARA " + comando + " " + qtdePassos + " PASSOS. ANDOU ATÉ O MOMENTO: " +passosDados);
                        System.out.println("CARGA DA BATERIA: " + bateria + "%");
                        System.out.println();
                        comandos += 1;
                        passosDados = 0;
                    }
                } else {
                    passosDados -= qtdePassos;
                    bateria -=qtdePassos*cargaPorPasso;
                }
            }

            if (!andou){
                System.out.println("COMANDO INVÁLIDO");
                System.out.println("CARGA DA BATERIA: " + bateria + "%");
            }
            
            if (bateria<=0) {
                System.out.println("CARGA DA BATERIA: 0%");
                System.out.println("ROBÔ MORREU :( ");    
                System.out.print("RECARREGANDO A BATERIA:");
                for(int i = 1; i <= 10; i++) {
                	System.out.print("|||");
                	Thread.sleep(500);
                }
                System.out.println();
                System.out.println("BATERIA EM 100%");
                System.out.println("TENTE NOVAMENTE!!!!!");    
                comandos=1;
                bateria=100;
            }
        }

        System.out.println("Obrigado!!!! Saí do labirinto!!!!");

    }
}

