package EX1;

import javax.swing.JOptionPane;

public class ContaPoupanca extends ContaBancaria {

    private int diaRendimento;

    public ContaPoupanca() {

        super();

        String diaTxt = JOptionPane.showInputDialog(
        "Digite o dia do rendimento:");

        this.diaRendimento = Integer.parseInt(diaTxt);
    }

    ///////////////////////////////////////

    public int getDiaRendimento() {
        return diaRendimento;
    }

    public void setDiaRendimento(int diaRendimento) {
        this.diaRendimento = diaRendimento;
    }

    ///////////////////////////////////////

    public void calcularNovoSaldo() {

        String taxaTxt = JOptionPane.showInputDialog(
        "Digite a taxa de rendimento:");

        double taxa = Double.parseDouble(taxaTxt);

        double novoSaldo =
        getSaldo() + (getSaldo() * taxa);

        setSaldo(novoSaldo);

        JOptionPane.showMessageDialog(null,
        "Novo saldo: R$ " + getSaldo());
    }
}