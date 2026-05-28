package EX2;

public class PecasImportadas extends Pecas {

    private float taxaImportacao;
    private float taxaFrete;


    public PecasImportadas(String nome,float custo,float lucro,float taxaImportacao,float taxaFrete){

        super(nome, custo, lucro);

        this.taxaImportacao = taxaImportacao;
        this.taxaFrete = taxaFrete;
    }

    @Override
    public void calcular(){

        valorFinal = (custo + lucro) + taxaImportacao + taxaFrete;
    }

    @Override
    public void exibir(){

        System.out.println("Peça Importada: " + nome);

        System.out.println("Custo: R$ " + custo);

        System.out.println("Lucro: R$ " + lucro);

        System.out.println("Taxa importação: R$ " + taxaImportacao);

        System.out.println("Taxa frete: R$ " + taxaFrete);

        System.out.println("Valor final: R$ " + valorFinal);
    }
}