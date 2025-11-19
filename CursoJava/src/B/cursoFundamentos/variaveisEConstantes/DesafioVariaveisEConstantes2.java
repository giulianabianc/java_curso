package B.cursoFundamentos.variaveisEConstantes;

public class DesafioVariaveisEConstantes2 {
    public static void main(String[] args) {
        final int SUB = 32;
        final double DIV = 5.0/9;
        double f = 270;
        double celsius = (f - SUB) * DIV;

        System.out.println(celsius);

        f = 2700;
        celsius = (f - SUB) * DIV;

        System.out.println(celsius);

        f = 140000;
        celsius = (f - SUB) * DIV;

        System.out.printf("%.2f",celsius);
    }
}
