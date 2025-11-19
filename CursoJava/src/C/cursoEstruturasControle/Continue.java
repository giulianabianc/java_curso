package C.cursoEstruturasControle;

import java.util.Scanner;

public class Continue {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);


        for (int i=1;i<=10;i++){
            if(i==5) continue;
            System.out.println(i);
        }
    }
}
