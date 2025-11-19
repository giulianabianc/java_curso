package C.cursoEstruturasControle.desafiosCurso;

import java.util.Scanner;

public class ExerciciosDeControle1 {
    public static void main(String[] args) {
        Scanner ler = new Scanner (System.in);

        System.out.print("informe um numero: ");
        int num = ler.nextInt();

        int verifcacaoPar = num %2;

        if (num>=0 && num<=10 && verifcacaoPar==0){
            System.out.println("seu numero esta entre 0 e 10 e é par");
        }
        else{
            System.out.println("seu numero nao é valido");
        }

    }
}
