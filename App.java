package EX3;

public class App {

    public static void main(String[] args) {

      
        Estadual e = new Estadual("Teclado", 100);

        e.calcular();

        e.exibir();

        System.out.println("\n-----------------\n");

    

        Nacional n = new Nacional("Monitor", 100);

        n.calcular();

        n.exibir();

        System.out.println("\n-----------------\n");

  

        Importado i = new Importado("Notebook", 100);

        i.calcular();

        i.exibir();
    }
}