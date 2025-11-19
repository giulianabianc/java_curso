package A.aulas.exerciciosClass;

import java.util.Scanner;

public class aula4ex2 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        System.out.print("Insira seu nome: ");
        String nome = ler.nextLine();

        System.out.print("Insira sua idade: ");
        int idade = ler.nextInt();

        if (idade>4 && idade<8) {
            System.out.println(nome + " irá fazer parte da categoria infantil A");
        }
        else if (idade>7 && idade<11) {
            System.out.println(nome + " irá fazer parte da categoria infantil B");
        }
        else if (idade>10 && idade<18) {
            System.out.println(nome + " irá fazer parte da categoria juvenil A");
        }
        else if (idade>18 && idade<90) {
            System.out.println(nome + " irá fazer parte da categoria adulto");
        }
        else {
            System.out.println(nome+" não faz parte de nenhuma categoria");
        }
        }

    }
