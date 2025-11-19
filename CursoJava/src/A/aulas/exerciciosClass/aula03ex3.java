package A.aulas.exerciciosClass;

import java.util.Scanner;

public class aula03ex3 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        System.out.print("Olá! Para calcular sua nota, insira as 4 notas:\n1ª nota: ");
        double nota1 = ler.nextDouble();

        System.out.print("2ª nota: ");
        double nota2 = ler.nextDouble();

        System.out.print("3ª nota: ");
        double nota3 = ler.nextDouble();

        System.out.print("4ª nota: ");
        double nota4 = ler.nextDouble();

        System.out.println("Sua média do trimestre é igual a "+(nota1+nota2+nota3+nota4)/4);
    }
}
