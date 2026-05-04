package segundaQuestao;

public class App {
    public static void main(String[] args){
        Funcionario fun1 = new Funcionario("Geraldo", 1000);
        Funcionario fun2 = new Funcionario("Robson", 1200);
        Funcionario fun3 = new Funcionario("Marlene", 1650);

        Funcionario[] funcionarios = {fun1,fun2, fun3};

        for(int i = 0; i<funcionarios.length; i++){
            double salario = funcionarios[i].getSalario();
            double novoSalario;
            System.out.println("Funcionário: " + funcionarios[i].getNome());
            if(salario<=1000){
              novoSalario = funcionarios[i].getSalarioBonificado(0.15);  
            }else if(salario>1000 && salario<=1500){
                novoSalario = funcionarios[i].getSalarioBonificado(0.1);
            }else{
                novoSalario = funcionarios[i].getSalarioBonificado(0.05);
            }
            System.out.println("Salário antigo: " + String.format("%.2f", salario));
            System.out.println("Salário novo: " + String.format("%.2f", novoSalario));
        }
    }
}
