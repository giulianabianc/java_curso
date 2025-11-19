package B.cursoFundamentos.variaveisEConstantes;

public class AreaCircunferencia {
    public static void main(String[] args) {
        double raio = 3.7;
        final double PI = 3.14;
        //o final transformará a variavel em constante, e nesses casos, é recomendado que se utilize letra maiúscula

        double areaResultado = PI * raio *raio;

        System.out.println("A área é igual a " + areaResultado + " metros quadrados (m²)");
    }
}
