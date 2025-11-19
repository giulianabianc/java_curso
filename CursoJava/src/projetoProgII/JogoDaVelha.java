package projetoProgII;

import java.util.Scanner;

public class JogoDaVelha {
    public static void main(String[] args) {

        Campo[][] jogo = new Campo[3][3];

        // === Inicializa todas as posições do tabuleiro ===
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                jogo[i][j] = new Campo();
            }
        }
        // ==================================================

        char simboloDaVez = 'X';
        Boolean jogando = true;
        String vencedor="";
        Scanner ler = new Scanner(System.in);

        System.out.println("\nJOGO DA VEIA - GIU \n");

        while (jogando){
            mostrarTabuleiroAtualizado(jogo);
            vencedor=verificacaoVencedor(jogo);
            if(!vencedor.equals("")){
                System.out.println("Jogador "+vencedor+" venceu!!");
                break;
            }
            try{
                jogando = false;
            }catch (Exception e){
                System.out.println("erro" + e.getMessage());
            }
        }
        System.out.println("\n Fim de jogo!");

    }
    public static void mostrarTabuleiroAtualizado(Campo[][] jogo){
        //limparTela();
        System.out.println("      0   1   2");
        System.out.println(" 0    " + jogo[0][0].getSimbolo() +" | " + jogo[0][1].getSimbolo() +" | " + jogo[0][2].getSimbolo());
        System.out.println("   __________________");
        System.out.println(" 1    " + jogo[1][0].getSimbolo() +" | " + jogo[1][1].getSimbolo() +" | " + jogo[1][2].getSimbolo());
        System.out.println("   __________________");
        System.out.println(" 2    " + jogo[2][0].getSimbolo() +" | " + jogo[2][1].getSimbolo() +" | " + jogo[2][2].getSimbolo());
    }

    public static void limparTela() {
        for(int cont=0;cont<200;cont++){
            System.out.println("");
        }
    }
    public static int[] jogar(Scanner ler,char simboloDaVez){
        int p[]=new int[2];
        System.out.printf("%s Sc\n","Quem joga: ", simboloDaVez);
        return p;
    }


    public static Boolean verificarJogada(Campo[][] jogo, int p[], char simboloDaVez) {

        if(jogo[p[0]][p[1]].getSimbolo()==' '){
            jogo[p[0]][p[1]].setSimbolo(simboloDaVez);
            return true;
        }else{
            return false;
        }
    }

    public static String verificacaoVencedor(Campo[][] jogo) {
        return "";
    }
}