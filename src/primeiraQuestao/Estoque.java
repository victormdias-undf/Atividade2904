package primeiraQuestao;

public class Estoque {
    private String nomeProduto;
    private double precoProduto;
    private int qnt;
    private String type;

    public Estoque(String nome, double preco, int qnt, String type){
        this.nomeProduto = nome;
        this.precoProduto = preco;
        this.qnt = qnt;
        this.type = type;
    }
    public String getNome(){
        return nomeProduto;
    }
    public double getPrecoProd(){
        return precoProduto;
    }
    public int getQuantidade(){
        return qnt;
    }
    public String getType(){
        return type;
    }
    public double getTotalPreco(){
        return qnt*precoProduto;
    }
    public void setQuantidade(int qnt){
        this.qnt+=qnt;
    }public void retirarQuantidade(int qnt){
        if(this.qnt-qnt<0){
            System.out.println("impossível retirar, retirada maior que a quantidade");
        }else{
            this.qnt-=qnt;
        }
    }

    public void printarInformacao(){
        String extra = type=="KG"?"/KG":"";
        System.out.println("Nome:" + this.nomeProduto);
        System.out.println("Preco: R$"+ this.precoProduto+ extra );
        System.out.println("Quantidade: " + this.qnt);
        System.out.println("Total: " + getTotalPreco());

    }

}
