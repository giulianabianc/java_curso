package C.cursoEstruturasControle.desafiosCurso;

import java.util.Scanner;

public class ExerciciosDeControle7 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        int numeros = 0;
        int somadorDeNumeros = 0;

        while(numeros>=0) {
            System.out.print("Numero para calcular");
            numeros = ler.nextInt();

            if (numeros >= 0) {
                somadorDeNumeros += numeros; //// Isso é igual a somadorDeNumeros = somadorDeNumeros + numero
                System.out.printf("\nSoma até o momento: %d\n", somadorDeNumeros);
            }

        }

    }

}
