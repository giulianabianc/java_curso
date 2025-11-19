package F.classe;

public class ProdutoTeste {
    public static void main(String[] args) {

        Produto p1 = new Produto();
        p1.nome = "Caderno";
        p1.preco = 25.00;
        p1.desconto= 0.10; //10% de desconto

        var p2 = new Produto();
        p2.nome = "Caneta rosa";
        p2.preco = 17.70;
        p2.desconto= 0.15; //15% de desconto

        System.out.println(p2.nome+" "+ p2.desconto);
        System.out.println(p2.preco);
    }
}
