package A.aulas.exerciciosClass;

import java.util.Scanner;

public class aula03ex2 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        System.out.print("Insira seu nome: ");
        String nome = ler.next();

        System.out.print("Insira seu sobrenome: ");
        String sobrenome = ler.next();

        System.out.println("Bem-vindo "+ nome+ " " +sobrenome+ "!!");

    }
}
