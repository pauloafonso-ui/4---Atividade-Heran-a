package EX3;

public class Estadual extends Produto {

    private double imposto = 0.10;


    public Estadual(String descricao, double valor){

        super(descricao, valor);
    }



    @Override
    public void calcular(){

        valorFinal = valor + (valor * imposto);
    }
}