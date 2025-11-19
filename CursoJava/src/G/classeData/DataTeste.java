package G.classeData;

public class DataTeste {
    public static void main(String[] args) {
        Data d1 = new Data();
        d1.dia = 6;
        d1.mes = "janeiro";
        d1.ano = 2007;
        System.out.println(d1.dia+ " "+ d1.mes+ " de "+d1.ano);

        var d2 = new Data();
        d2.mes = "março";
        d2.dia = 8;
        d2.ano = 2009;
        System.out.println(d2.dia+ " "+ d2.mes+ " de "+d2.ano);

    }
}
