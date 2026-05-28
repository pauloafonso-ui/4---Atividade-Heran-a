package EX1;

import javax.swing.JOptionPane;

public class Contas {

    public static void main(String[] args) {

        String opcao = JOptionPane.showInputDialog("1 - Conta Poupança\n" + "2 - Conta Especial");

        if(opcao.equals("1")){

            ContaPoupanca cp = new ContaPoupanca();

            cp.depositar();
            cp.sacar();
            cp.calcularNovoSaldo();
            cp.exibir();

        }


        else if(opcao.equals("2")){

            ContaEspecial ce = new ContaEspecial();

            ce.depositar();
            ce.sacar();
            ce.exibir();
        }

        else{

            JOptionPane.showMessageDialog(null,"Opção inválida!");
        }
    }
}