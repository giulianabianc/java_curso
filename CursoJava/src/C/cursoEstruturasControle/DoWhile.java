package C.cursoEstruturasControle;

import java.util.Scanner;

public class DoWhile {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        String texto = "por favor";

        //diferente do while que tem a possibilidade de nao ser executado, o DO WHILE irá pelo menos ser executado 1x
        do {
            System.out.println("Você precisa falar "
                    + "\nas palavras mágicas...");
            System.out.print("Quer sair? ");
            texto = entrada.nextLine();
        } while(!texto.equalsIgnoreCase("por favor"));

        System.out.println("Obrigado!");
        entrada.close();
    }
}