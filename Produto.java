package EX3;

public class Produto {

    protected String descricao;
    protected double valor;
    protected double valorFinal;



    public Produto(String descricao, double valor){

        this.descricao = descricao;
        this.valor = valor;
    }

 

    public void calcular(){

        valorFinal = valor;
    }

  

    public void exibir(){

        System.out.println("Descrição: " + descricao);

        System.out.println("Valor base: R$ " + valor);

        System.out.println("Valor final: R$ " + valorFinal);
    }
}