package EX1;

import javax.swing.JOptionPane;

public class ContaBancaria {
   private String cliente;
   private int numeroDaConta; 
   private double saldo;

   public ContaBancaria(){
    JOptionPane.showMessageDialog(null, "Seja bem vindo! Vamos criar sua conta.");
    cliente = JOptionPane.showInputDialog("Insira seu nome:","Ex:João");
    setCliente(cliente);
    String numeroDaContaTxt = JOptionPane.showInputDialog("Insira o número da conta:","Ex:12345");
    int numeroDaConta = Integer.parseInt(numeroDaContaTxt);
    setNumeroDaConta(numeroDaConta);
    this.saldo = 0;

    }
   
   public String getCliente() {
    return cliente; 
    }

   public void setCliente(String cliente) {
    this.cliente = cliente;
   }

   public int getNumeroDaConta() {
     return numeroDaConta;

   }

   public void setNumeroDaConta(int numeroDaConta) {
     if (numeroDaConta>99999 && numeroDaConta<1000000){
       this.numeroDaConta = numeroDaConta;
    }else{
        JOptionPane.showMessageDialog(null,"ERRO!");
        JOptionPane.showMessageDialog(null,"Número da conta deve possuir 6 digitos!");
   
   }
}

   public double getSaldo() {
    return saldo;
   }

   public void setSaldo(double saldo) {
    this.saldo = saldo;
   }

   ///////////////////////////////////////////////

   public void sacar(){

    JOptionPane.showMessageDialog(null, "Seu saldo no momento é de R$" + this.getSaldo() +"\nQuanto deseja sacar?" );
    String valorTxt = JOptionPane.showInputDialog("Insira o valor desejado","Ex:10.00");
    double valor = Double.parseDouble(valorTxt);

    if (valor<=getSaldo()){
    saldo = saldo-valor;
    JOptionPane.showMessageDialog(null, "Seu saque realizado no valor de R$" + valor + " foi efetuado com sucesso!");
     
   }else{
        JOptionPane.showMessageDialog(null, "Erro! Valor acima do disponível!");
   
      }
    


   }
   public void depositar(){
    String valorTxt = JOptionPane.showInputDialog("Insira qual valor deseja depositar:","Ex:10,00");
    double valor = Double.parseDouble(valorTxt);
    if(valor>0){
    saldo = saldo + valor;
    JOptionPane.showMessageDialog(null,"Depósito no valor de R$ " + valor + " efetuado com sucesso!");
   }else{
      JOptionPane.showMessageDialog(null, "Erro! valor dever ser maior do que zero!");
   }
}

   public void exibir(){
    JOptionPane.showMessageDialog(null,
      "Cliente:"+this.getCliente()+
      "\nNúmero da conta: " +this.getNumeroDaConta()+
      "\nSaldo: R$"+this.getSaldo());
   }



}
