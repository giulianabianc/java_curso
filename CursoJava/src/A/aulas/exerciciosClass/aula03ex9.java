package A.aulas.exerciciosClass;

import java.util.Scanner;

public class aula03ex9 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        System.out.print("Insira o 1º número: ");
        double num1 = ler.nextDouble();

        System.out.println("Insira o 2º número: ");
        double num2 = ler.nextDouble();

        final double soma = num1 + num2;
        final double mult = num1*num2;

        System.out.println("A soma dos números é igual a "+soma+", enquanto a multiplicação é igual a "+mult);

    }
}
