package EX3;

public class Nacional extends Produto {

    private double imposto = 0.10;
    private double taxa = 0.05;


    public Nacional(String descricao, double valor){

        super(descricao, valor);
    }


    @Override
    public void calcular(){

        valorFinal = valor + (valor * imposto) + (valor * taxa);
    }
}