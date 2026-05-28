package EX3;

public class Importado extends Produto {

    private double imposto = 0.10;
    private double taxa = 0.05;
    private double taxaImportacao = 0.05;


    public Importado(String descricao, double valor){

        super(descricao, valor);
    }



    @Override
    public void calcular(){

        valorFinal = valor + (valor * imposto) + (valor * taxa) + (valor * taxaImportacao);
    }
}