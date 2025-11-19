package H.classeAluno;

public class Aluno {

    String nome;
    float notaUm;
    float notaDois;
    float notaTres;
    float media;

    float CalculaMedia() {
        media = (notaUm + notaDois + notaTres) / 3;
        return media;
    }

    String retornaStatusMedia(){

        if (media >= 8) {
            return "aprovado";
            //System.out.println("Sua nota foi: " + CalculaMedia + " Portanto, " + nome + " está reprovado!");
        } else if (media < 8 && media > 3) {
            return "recuperação";
            //System.out.println("Sua nota foi: " + CalculaMedia + " Portanto, " + nome + " está em recuperação!");
        } else {
            return "reprovado";
            //System.out.println("Sua nota foi: " + CalculaMedia + " Portanto, " + nome + " foi Reprovado");
        }


    }



    }
