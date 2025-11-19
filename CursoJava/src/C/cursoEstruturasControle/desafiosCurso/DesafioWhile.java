package C.cursoEstruturasControle.desafiosCurso;

import java.util.Scanner;

public class DesafioWhile {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double nota = 0;
        int quantidadeDeNotas = 0;
        double total = 0;

        while(nota !=-1) {
            System.out.print("Nota: ");
            nota = entrada.nextDouble();

            if (nota >= 0 && nota <= 10){
                total+=nota;
                quantidadeDeNotas++;

           }
        }
        double media = total/quantidadeDeNotas;
        System.out.println("Média: "+media);


    }
}
