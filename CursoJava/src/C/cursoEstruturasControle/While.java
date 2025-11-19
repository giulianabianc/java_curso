package C.cursoEstruturasControle;

import java.util.Scanner;

public class While {

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int contador = 0;

        while (contador <= 20) {
            System.out.printf("i = %d%n", contador);
            contador += 2;
        }
    }
}

