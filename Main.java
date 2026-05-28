package EX2;

public class Main {

    public static void main(String[] args) {


        Pecas p1 = new Pecas("Memória Ram", 100, 20);

        p1.calcular();

        p1.exibir();


        System.out.println("\n-------------------\n");


        PecasImportadas p2 = new PecasImportadas("Placa de vídeo",1000,200,150,50);

        p2.calcular();

        p2.exibir();
    }
}