package primeiraQuestao;

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        //O sistema funciona da seguinte forma: é necessário criar o produto, e adiciona-lo a array, 
        // o sistema se adapta a medida que vai sendo adicionando estoques novos
        Estoque banana = new Estoque("Banana", 30.00, 15, "KG");
        Estoque maca = new Estoque("Maca", 30.00, 12, "KG");
        Estoque celular = new Estoque("celular", 1900.00, 18, "UN");
        Estoque microondas = new Estoque("Micro-ondas", 350.00, 10, "UN");
        Estoque[] estoques = {banana, celular, microondas, maca};
        Scanner scan = new Scanner(System.in);
        int escolha=0;
        int max = 0;
        do{
        int i=0;
        System.out.println("Lista de produtos: (Selecione a opção para escolher)\n");
        for(;i<estoques.length; i++){
            System.out.println((i+1)+" "+ estoques[i].getNome());
        }
        i=i+1;
        System.out.println("\n"+(i)+" "+"Adicionar estoque");
        System.out.println((i+1)+" "+"Retirar estoque");
        System.out.println((i+2)+" "+"Sair");
        max=i;
        escolha = scan.nextInt();
        if((escolha-1)<estoques.length){
            estoques[escolha-1].printarInformacao();
        }
        if(escolha==(i+1)){
            System.out.println("Escolha o produto: (Selecione a opção para escolher)\n");
            int j=0;
            int alter;
            for(;j<estoques.length; j++){
                System.out.println((j+1)+" "+ estoques[j].getNome());
            }
            alter = scan.nextInt();
            System.out.println("Digite a quantidade a ser retirada: ");
            int qnt = scan.nextInt();
            estoques[alter-1].retirarQuantidade(qnt);
        }
        if(escolha==i){
            
            System.out.println("Escolha o produto: (Selecione a opção para escolher)\n");
            int j=0;
            int alter =0;
            for(;j<estoques.length; j++){
                System.out.println((j+1)+" "+ estoques[j].getNome());
            }
            alter = scan.nextInt();
            System.out.println("Digite a quantidade a ser adicionada: ");
            int qnt = scan.nextInt();
            estoques[alter-1].setQuantidade(qnt);
        }
        }while(escolha!=(max+2));
        scan.close();
    }
}
