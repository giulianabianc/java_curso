package B.cursoFundamentos.variaveisEConstantes;

public class OperadoresLogicos {

    public static void main(String[] args) {

    boolean condicao1 = true;
    boolean condicao2 = 3 > 7;

//        System.out.println(condicao1 && condicao2);
//        System.out.println(condicao1 || condicao2);
//        System.out.println(condicao1 ^ condicao2);
//        System.out.println(!condicao1);
//        System.out.println(!condicao2);

        boolean trabalho1 = false;
        boolean trabalho2 = false;

        boolean sorvete = (trabalho1 || trabalho2);
        System.out.println("tomar sorvete? = "+ sorvete);

        boolean tv30 = (trabalho1 ^ trabalho2);
        System.out.println("tv de 30? = "+ tv30);

        boolean tv50 = (trabalho1 && trabalho2);
        System.out.println("tv de 50? = "+ tv50);

        boolean saircasa = (trabalho1 || trabalho2);
        System.out.println("vão sair de casa? = "+ saircasa);

        boolean saircasa2 = (!sorvete);
        System.out.println("mais saudavel? = "+ saircasa2);
    }
}
