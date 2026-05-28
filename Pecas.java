package EX2;

public class Pecas {

    protected String nome;
    protected float custo;
    protected float lucro;
    protected float valorFinal;

  

    public Pecas(String nome, float custo, float lucro){

        this.nome = nome;
        this.custo = custo;
        this.lucro = lucro;
    }


    public void calcular(){

        valorFinal = custo + lucro;
    }



    public void exibir(){

        System.out.println("Peça: " + nome);

        System.out.println("Custo: R$ " + custo);

        System.out.println("Lucro: R$ " + lucro);

        System.out.println("Valor final: R$ " + valorFinal);
    }
}