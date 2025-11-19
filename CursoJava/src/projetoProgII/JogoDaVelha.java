package projetoProgII;

import java.util.Random;
import java.util.Scanner;

public class JogoDaVelha {
    public static void main(String[] args) {

        Campo[][] jogo = new Campo[3][3];
        Scanner ler = new Scanner(System.in);

        System.out.println("Jogar contra outro jogador (J) ou contra máquina (M)?");
        String modo = ler.nextLine().toUpperCase();
        boolean contraMaquina = modo.equals("M");

        char simboloJogador1;
        do {
            System.out.print("Jogador 1, escolha seu símbolo (X/O): ");
            simboloJogador1 = ler.nextLine().trim().toUpperCase().charAt(0);
        } while (simboloJogador1 != 'X' && simboloJogador1 != 'O');
        char simboloJogador2 = (simboloJogador1 == 'X') ? 'O' : 'X';

        System.out.println(contraMaquina ?
                ("Você: " + simboloJogador1 + " | Máquina: " + simboloJogador2 )
                : ("Jogador 1: " + simboloJogador1 + " | Jogador 2: " + simboloJogador2));

        Random rnd = new Random();
        boolean jogador1Comeca = rnd.nextBoolean();
        char simboloDaVez = jogador1Comeca ? simboloJogador1 : simboloJogador2;
        System.out.println(
                (jogador1Comeca ? (contraMaquina ? "Você" : "Jogador 1") : (contraMaquina ? "Máquina" : "Jogador 2"))
                        + " começa jogando (" + simboloDaVez + ")");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                jogo[i][j] = new Campo();
            }
        }

        boolean jogando = true;
        String vencedor = "";

        System.out.println("\nJOGO DA VEIA - GIU \n");

        while(jogando){
            mostrarTabuleiroAtualizado(jogo);
            vencedor = verificacaoVencedor(jogo);
            if (!vencedor.isEmpty()) {
                System.out.println("Jogador " + vencedor + " venceu!!");
                jogando = false;
                continue;
            }

            if (deuVelha(jogo)){
                System.out.println("Deu velha!!!");
                jogando = false;
                continue;
            }

            int[] jogadaAtual;

            boolean vezDaMaquina = contraMaquina && simboloDaVez == simboloJogador2;
            if (vezDaMaquina) {
                jogadaAtual = jogadaMaquina(jogo);
            } else {
                jogadaAtual = jogar(ler, simboloDaVez);
            }

            try {
                if (verificarJogada(jogo, jogadaAtual, simboloDaVez)) {
                    simboloDaVez = (simboloDaVez == simboloJogador1) ? simboloJogador2 : simboloJogador1;
                }
            } catch (Exception e){
                System.out.println("erro " + e.getMessage());
            }
        }
        System.out.println("\n Fim de jogo!");

    }
    public static void mostrarTabuleiroAtualizado(Campo[][] jogo){
        limparTela();
        System.out.println("      0   1   2");
        System.out.println(" 0    " + jogo[0][0].getSimbolo() +" | " + jogo[0][1].getSimbolo() +" | " + jogo[0][2].getSimbolo());
        System.out.println("   __________________");
        System.out.println(" 1    " + jogo[1][0].getSimbolo() +" | " + jogo[1][1].getSimbolo() +" | " + jogo[1][2].getSimbolo());
        System.out.println("   __________________");
        System.out.println(" 2    " + jogo[2][0].getSimbolo() +" | " + jogo[2][1].getSimbolo() +" | " + jogo[2][2].getSimbolo());
    }

    public static void limparTela() {
        for(int cont=0;cont<200;cont++){
            System.out.println();
        }
    }
    public static int[] jogar(Scanner ler, char simboloDaVez){
        int[] p =new int[2];
        System.out.printf("%s %c%n", "Quem joga: ", simboloDaVez);
        System.out.println("Informa a linha: ");
        p[0] = ler.nextInt();
        System.out.println("Informa a coluna: ");
        p[1] = ler.nextInt();
        return p;
    }

    public static boolean verificarJogada(Campo[][] jogo, int p[], char simboloDaVez) {
        if(jogo[p[0]][p[1]].getSimbolo()==' '){
            jogo[p[0]][p[1]].setSimbolo(simboloDaVez);
            return true;
        } else{
            System.out.println("Posição já ocupada! Tente novamente.");
            return false;
        }
    }

    public static int[] jogadaMaquina(Campo[][] jogo) {
        Random rnd = new Random();
        int[] jogada = new int[2];
        while(true) {
            int l = rnd.nextInt(3);
            int c = rnd.nextInt(3);
            if(jogo[l][c].getSimbolo() == ' ') {
                jogada[0] = l;
                jogada[1] = c;
                break;
            }
        }
        System.out.println("A máquina jogou na linha " + jogada[0] + ", coluna " + jogada[1]);
        return jogada;
    }

    public static boolean deuVelha(Campo[][] jogo) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (jogo[i][j].getSimbolo() == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    public static String verificacaoVencedor(Campo[][] jogo) {
        for (int l = 0; l < 3; l++) {
            char s = jogo[l][0].getSimbolo();
            if (s != ' ' && s == jogo[l][1].getSimbolo() && s == jogo[l][2].getSimbolo()) {
                return String.valueOf(s);
            }
        }

        for (int c = 0; c < 3; c++) {
            char s = jogo[0][c].getSimbolo();
            if (s != ' ' && s == jogo[1][c].getSimbolo() && s == jogo[2][c].getSimbolo()) {
                return String.valueOf(s);
            }
        }

        char s = jogo[0][0].getSimbolo();
        if (s != ' ' && s == jogo[1][1].getSimbolo() && s == jogo[2][2].getSimbolo()) {
            return String.valueOf(s);
        }

        s = jogo[0][2].getSimbolo();
        if (s != ' ' && s == jogo[1][1].getSimbolo() && s == jogo[2][0].getSimbolo()) {
            return String.valueOf(s);
        }

        return "";
    }
}