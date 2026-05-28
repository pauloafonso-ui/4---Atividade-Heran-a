package EX1;

import javax.swing.JOptionPane;

public class ContaEspecial extends ContaBancaria {

    private double limite;

    public ContaEspecial() {

        super();

        String limiteTxt = JOptionPane.showInputDialog(
        "Digite o limite da conta:");

        this.limite = Double.parseDouble(limiteTxt);
    }

    ///////////////////////////////////////

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    ///////////////////////////////////////

    @Override
    public void sacar() {

        String valorTxt = JOptionPane.showInputDialog(
        "Digite o valor do saque:");

        double valor = Double.parseDouble(valorTxt);

        if(valor > 0 &&
        valor <= (getSaldo() + limite)){

            setSaldo(getSaldo() - valor);

            JOptionPane.showMessageDialog(null,
            "Saque realizado!");

        }else{

            JOptionPane.showMessageDialog(null,
            "Limite insuficiente!");
        }
    }
}