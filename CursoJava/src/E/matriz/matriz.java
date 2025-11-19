package E.matriz;

import java.util.Scanner;

public class matriz {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int[][] matriz = new int[2][3];
        int[]   array = new int[1];

        for(int linha = 0; linha < 2; linha++){
            for(int coluna = 0; coluna < 3; coluna++){
                System.out.print("Informe um numero: ");
                int valor = ler.nextInt();
                matriz[linha][coluna] = valor;
            }
        }

        for(int i = 0; i < 5; i++){
            for(int j = 0; j < 5; j++){
                System.out.printf("%d", matriz[i][j]);
            }
            System.out.println("");
        }

    }
}
