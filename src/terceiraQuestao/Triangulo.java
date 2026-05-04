package terceiraQuestao;

public class Triangulo {
    private final int a, b, c;
    public Triangulo(int a, int b, int c){
        this.a = a;
        this.b = b;
        this.c = c;
    }
    boolean isValid(){
        return (((this.a+this.b)>this.c) && ((this.c+this.b)>this.a) && ((this.a+this.c)>this.b));
    }
    public double getArea(){
        if(isValid()){
            double p = (a+b+c)/2;
            double ap = p-this.a;
            double bp = p-this.b;
            double cp = p-this.c;
            return Math.sqrt(p*ap*bp*cp);
        }else{
            System.out.println("Triangulo não é válido");
            return 0;
        }
        
    }
}
