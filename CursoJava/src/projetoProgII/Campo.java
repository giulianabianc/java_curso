package projetoProgII;

public class Campo {

    private char simbolo;
    public Campo(){
        this.simbolo=' ';
    }
    public char getSimbolo(){
        if(this.simbolo != ' '){
            return this.simbolo;
        }
        else{
            return 0;
        }
    }
    public void setSimbolo(char simbolo){
        if(this.simbolo==' '){
            this.simbolo=simbolo;
    }else{
            System.out.println("O campo já está sendo utilizado");
        }
    }
}


