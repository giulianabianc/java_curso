package B.cursoFundamentos.variaveisEConstantes;

import java.util.Scanner;

public class DesafioVariaveisEConstantes {
    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);

        final int SUB = 32;
        final double DIV = 5.0/9;

        System.out.print("Para fazer a conversão de Fº -> Cº, informe o valor em Fº: ");
        double numF = ler.nextDouble();

        double celsius = (numF - SUB) * DIV;

        System.out.println("O valor " + numF + "em Fahrenheit (Fº) será igual a " + celsius + "Cº");
    }
}
