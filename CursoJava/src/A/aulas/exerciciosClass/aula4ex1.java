package A.aulas.exerciciosClass;

import java.util.Scanner;

public class aula4ex1 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        System.out.print("Escreva o mês desejado:");
        String mes = ler.nextLine();

        if (mes.equalsIgnoreCase("janeiro")) {
            System.out.println("1");}
        else if (mes.equalsIgnoreCase("fevereiro")) {
                System.out.println("2");
            }
        else if (mes.equalsIgnoreCase("março")) {
            System.out.println("3");
        }
        else if (mes.equalsIgnoreCase("abril")) {
            System.out.println("4");
        }
        else if (mes.equalsIgnoreCase("maio")) {
            System.out.println("5");
        }
        else if (mes.equalsIgnoreCase("junho")) {
            System.out.println("6");
        }
        else if (mes.equalsIgnoreCase("julho")) {
            System.out.println("7");
        }
        else{
            System.out.println("valor invalido");
        }

    }
}

