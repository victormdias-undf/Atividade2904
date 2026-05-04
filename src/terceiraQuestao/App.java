package terceiraQuestao;

public class App {
    public static void main(String[] args) throws Exception {
        Triangulo tr1 = new Triangulo(3, 4, 5);
        Triangulo tr2 = new Triangulo(10, 12, 4);
        System.out.println("Area do triangulo X: " + tr1.getArea());
        System.out.println("Area do triangulo Y: " + tr2.getArea());
        String resposta = tr1.getArea()<tr2.getArea() ? "X é menor que Y": "X é maior que Y";
        System.out.println(resposta);
    }
}
