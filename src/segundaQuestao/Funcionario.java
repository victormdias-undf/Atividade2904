package segundaQuestao;

public class Funcionario {
    private String nome;
    private final double salario;
    public Funcionario(String nome, double salario){
        this.nome = nome;
        this.salario = salario;
    }

    public double getSalario(){
        return salario;
    }
    public String getNome(){
        return nome;
    }
    public double getSalarioBonificado(double boni){
        return salario+(salario*boni);
    }
}
