package H.classeAluno;

public class AlunoTeste {
    public static void main(String[] args) {
        Aluno a1 = new Aluno();


        a1.nome = "Giuliana";
        a1.notaUm = 10;
        a1.notaDois = 8;
        a1.notaTres = 10;

        System.out.println("O aluno(a) "+a1.nome+" possui uma média igual a: "+a1.CalculaMedia()+". E foi "+a1.retornaStatusMedia()+"!");

    }
}